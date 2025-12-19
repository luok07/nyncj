package com.zdww.agro.exam.modules.qu.service.impl;

import cn.hutool.crypto.digest.DigestUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.core.exception.ServiceException;
import com.zdww.agro.exam.core.utils.BeanMapper;
import com.zdww.agro.exam.modules.qu.dto.QuAnswerDTO;
import com.zdww.agro.exam.modules.qu.dto.QuDTO;
import com.zdww.agro.exam.modules.qu.dto.QuListResultDTO;
import com.zdww.agro.exam.modules.qu.dto.export.QuExportDTO;
import com.zdww.agro.exam.modules.qu.dto.ext.QuDetailDTO;
import com.zdww.agro.exam.modules.qu.dto.request.QuQueryReqDTO;
import com.zdww.agro.exam.modules.qu.entity.Qu;
import com.zdww.agro.exam.modules.qu.entity.QuRepo;
import com.zdww.agro.exam.modules.qu.enums.QuType;
import com.zdww.agro.exam.modules.qu.mapper.QuMapper;
import com.zdww.agro.exam.modules.qu.service.QuAnswerService;
import com.zdww.agro.exam.modules.qu.service.QuRepoService;
import com.zdww.agro.exam.modules.qu.service.QuService;
import com.zdww.agro.exam.modules.repo.service.RepoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * <p>
 * 语言设置 服务实现类
 * </p>
 *
 * @author ww
 * @since 2020-05-25 10:17
 */
@Slf4j
@Service
public class QuServiceImpl extends ServiceImpl<QuMapper, Qu> implements QuService {

    @Autowired
    private QuAnswerService quAnswerService;

    @Autowired
    private QuRepoService quRepoService;

    @Autowired
    private RepoService repoService;

    @Override
    public IPage<QuDTO> paging(PagingReqDTO<QuQueryReqDTO> reqDTO) {

        //创建分页对象
        Page page = new Page<>(reqDTO.getCurrent(), reqDTO.getSize());

        //转换结果
        IPage<QuDTO> pageData = baseMapper.paging(page, reqDTO.getParams());
        return pageData;
    }
    @Override
    public IPage<QuListResultDTO> pagingNew(PagingReqDTO<QuQueryReqDTO> reqDTO) {

        //创建分页对象
        Page page = new Page<>(reqDTO.getCurrent(), reqDTO.getSize());

        //转换结果
        IPage<QuListResultDTO> pageData = baseMapper.pagingNew(page, reqDTO.getParams());
        return pageData;
    }

    @Override
    public List<Qu> listByRandom(String repoId, Integer quType, Integer level, List<String> excludes, Integer size) {
        return baseMapper.listByRandom(repoId, quType, level, excludes, size);
    }

    @Override
    public QuDetailDTO detail(String id) {

        QuDetailDTO respDTO = new QuDetailDTO();
        Qu qu = this.getById(id);
        BeanMapper.copy(qu, respDTO);

        List<QuAnswerDTO> answerList = quAnswerService.listByQu(id);
        respDTO.setAnswerList(answerList);

        List<String> repoIds = quRepoService.listByQu(id);
        respDTO.setRepoIds(repoIds);

        return respDTO;
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void save(QuDetailDTO reqDTO) {


        // 校验数据
        this.checkData(reqDTO, "");

        Qu qu = new Qu();
        BeanMapper.copy(reqDTO, qu);

        String content = reqDTO.getContent();
        StringBuilder stringBuilder = new StringBuilder(reqDTO.getRepoIds().toString());
        stringBuilder.append("@");
        stringBuilder.append(reqDTO.getQuType());
        stringBuilder.append("@");
        stringBuilder.append(content);
        stringBuilder.append("@");
        List<QuAnswerDTO> answerList = reqDTO.getAnswerList();
        for (QuAnswerDTO quAnswerDTO : answerList) {
            if(reqDTO.getQuType()==4){
                quAnswerDTO.setIsRight(Boolean.TRUE);
            }
            stringBuilder.append(quAnswerDTO.getContent()+"#"+quAnswerDTO.getIsRight()+"$");
        }
        String sha256Hex = DigestUtil.sha256Hex(stringBuilder.toString());
        qu.setQuSha(sha256Hex);
        QueryWrapper<Qu> wrapper = new QueryWrapper<>();
        wrapper.eq("qu_sha", sha256Hex);
        Qu one = this.getOne(wrapper);
        if(one != null && sha256Hex.equals(one.getQuSha())){
            throw new ServiceException(1, "题目【"+content+"】已存在！");
        }else{
            // 更新
            this.saveOrUpdate(qu);

            // 保存全部问题
            quAnswerService.saveAll(qu.getId(), reqDTO.getAnswerList());

            // 保存到题库
            quRepoService.saveAll(qu.getId(), qu.getQuType(), reqDTO.getRepoIds());
        }


    }

    @Override
    public List<QuExportDTO> listForExport(QuQueryReqDTO query) {
        return baseMapper.listForExport(query);
    }

    @Override
    public int importExcel(List<QuExportDTO> dtoList) {

        //根据题目名称分组
        Map<Integer, List<QuExportDTO>> anMap = new HashMap<>(16);

        //题目本体信息
        Map<Integer, QuExportDTO> quMap = new HashMap<>(16);

        //数据分组
        for (QuExportDTO item : dtoList) {

            // 空白的ID
            if (StringUtils.isEmpty(item.getNo())) {
                continue;
            }

            Integer key;
            //序号
            try {
                key = Integer.parseInt(item.getNo());
            } catch (Exception e) {
                continue;
            }

            //如果已经有题目了，直接处理选项
            if (anMap.containsKey(key)) {
                anMap.get(key).add(item);
            } else {
                //如果没有，将题目内容和选项一起
                List<QuExportDTO> subList = new ArrayList<>();
                subList.add(item);
                anMap.put(key, subList);
                quMap.put(key, item);
            }
        }

        int count = 0;
        try {

            //循环题目插入
            for (Integer key : quMap.keySet()) {

                QuExportDTO im = quMap.get(key);

                //题目基本信息
                QuDetailDTO qu = new QuDetailDTO();
                qu.setContent(im.getQContent());
                qu.setAnalysis(im.getQAnalysis());
                qu.setQuType(Integer.parseInt(im.getQuType()));
                qu.setCreateTime(new Date());

                //设置回答列表
                List<QuAnswerDTO> answerList = this.processAnswerList(anMap.get(key));
                //设置题目
                qu.setAnswerList(answerList);
                //设置引用题库
                qu.setRepoIds(im.getRepoList());
                // 保存答案
                this.save(qu);
                count++;
            }

        } catch (ServiceException e) {
            e.printStackTrace();
            throw new ServiceException(1, "导入出现问题，行：" + count + "，" + e.getMessage());
        }

        return count;
    }

    @Override
    public int importExcelNew(List<QuExportDTO> dtoList) {

        //根据题目名称分组
        Map<Integer, List<QuExportDTO>> anMap = new HashMap<>(16);

        //题目本体信息
        Map<Integer, QuExportDTO> quMap = new HashMap<>(16);

        //数据分组
        for (QuExportDTO item : dtoList) {

            // 空白的ID
            if (StringUtils.isEmpty(item.getNo())) {
                continue;
            }

            Integer key;
            //序号
            try {
                key = Integer.parseInt(item.getNo());
            } catch (Exception e) {
                continue;
            }

            //如果已经有题目了，直接处理选项
            if (anMap.containsKey(key)) {
                anMap.get(key).add(item);
            } else {
                //如果没有，将题目内容和选项一起
                List<QuExportDTO> subList = new ArrayList<>();
                subList.add(item);
                anMap.put(key, subList);
                quMap.put(key, item);
            }
        }

        int count = 1;
        try {

            //循环题目插入
            for (Integer key : quMap.keySet()) {

                QuExportDTO im = quMap.get(key);

                //题目基本信息
                QuDetailDTO qu = new QuDetailDTO();
                qu.setContent(im.getQContent());
                qu.setAnalysis(im.getQAnalysis());
                String quTypeCn = im.getQuType();
                int quType = 0;
                if("单选题".equals(quTypeCn)){
                    quType = 1;
                }else if("多选题".equals(quTypeCn)){
                    quType = 2;
                }else if("判断题".equals(quTypeCn)){
                    quType = 3;
                }
                qu.setQuType(quType);
                qu.setCreateTime(new Date());

                //设置回答列表
                List<QuAnswerDTO> answerList = this.processAnswerList(anMap.get(key));
                //设置题目
                qu.setAnswerList(answerList);
                //设置引用题库
                qu.setRepoIds(im.getRepoList());
                // 保存答案
                this.save(qu);
                count++;
            }

        } catch (ServiceException e) {
            e.printStackTrace();
            throw new ServiceException(1, "导入出现问题，【单选、多选、判断题】行：" + count + "，" + e.getMsg());
        }

        return count;
    }

    @Override
    public int importExcelFill(List<QuExportDTO> dtoList) {
        //根据题目名称分组
        Map<Integer, List<QuExportDTO>> anMap = new HashMap<>(16);

        //题目本体信息
        Map<Integer, QuExportDTO> quMap = new HashMap<>(16);

        //数据分组
        for (QuExportDTO item : dtoList) {

            // 空白的ID
            if (StringUtils.isEmpty(item.getNo())) {
                continue;
            }

            Integer key;
            //序号
            try {
                key = Integer.parseInt(item.getNo());
            } catch (Exception e) {
                continue;
            }

            //如果已经有题目了，直接处理选项
            if (anMap.containsKey(key)) {
                anMap.get(key).add(item);
            } else {
                //如果没有，将题目内容和选项一起
                List<QuExportDTO> subList = new ArrayList<>();
                subList.add(item);
                anMap.put(key, subList);
                quMap.put(key, item);
            }
        }

        int count = 1;
        try {

            //循环题目插入
            for (Integer key : quMap.keySet()) {

                QuExportDTO im = quMap.get(key);

                //题目基本信息
                QuDetailDTO qu = new QuDetailDTO();
                qu.setContent(im.getQContent());
                qu.setAnalysis(im.getQAnalysis());
                qu.setQuType(4);
                qu.setCreateTime(new Date());
                String aIsRightCn = im.getAIsRight();
                String aIsRight = "1";
                if("是".equals(aIsRightCn)){
                    aIsRight = "1";
                }else if("否".equals(aIsRightCn)){
                    aIsRight = "0";
                }
                qu.setIsOrder(aIsRight);

                //设置回答列表
                List<QuAnswerDTO> answerList = this.processAnswerList(anMap.get(key));
                //设置题目
                qu.setAnswerList(answerList);
                //设置引用题库
                qu.setRepoIds(im.getRepoList());
                // 保存答案
                this.save(qu);
                count++;
            }

        } catch (ServiceException e) {
            e.printStackTrace();
            throw new ServiceException(1, "【填空题】导入出现问题，行：" + count + "，" + e.getMsg());
        }

        return count;
    }

    @Override
    public int importExcelSaq(List<QuExportDTO> dtoList) {
        int count = 1;
        try {

            //循环题目插入
            for (QuExportDTO im : dtoList) {

                //题目基本信息
                QuDetailDTO qu = new QuDetailDTO();
                qu.setContent(im.getQContent());
                qu.setQuType(5);
                qu.setCreateTime(new Date());
                QuAnswerDTO answerDTO = new QuAnswerDTO();
                answerDTO.setIsRight(Boolean.TRUE);
                answerDTO.setContent(im.getAContent());

                //设置回答列表
                List<QuAnswerDTO> answerList = new ArrayList<>();
                answerList.add(answerDTO);
                //设置题目
                qu.setAnswerList(answerList);
                //设置引用题库
                qu.setRepoIds(im.getRepoList());
                // 保存答案
                this.save(qu);
                count++;
            }

        } catch (ServiceException e) {
            throw new ServiceException(1, "导入出现问题，【简答题】行：" + count + "，" + e.getMsg());
        }

        return count;
    }

    @Override
    @Transactional
    public Boolean deleteByIds(List<String> quIds) {
        //根据ID删除 el_qu
        this.removeByIds(quIds);
        // 根据ID删除试题选项
        quAnswerService.removeByQuIds(quIds);
        // 根据qu_id 删除 el_qu_repo
        QueryWrapper<QuRepo> wrapper = new QueryWrapper<>();
        wrapper.lambda()
                .in(QuRepo::getQuId, quIds);
        return quRepoService.remove(wrapper);

    }

    /**
     * 处理回答列表
     *
     * @param importList
     * @return
     */
    private List<QuAnswerDTO> processAnswerList(List<QuExportDTO> importList) {

        List<QuAnswerDTO> list = new ArrayList<>(16);
        int i = 1;
        for (QuExportDTO item : importList) {
            QuAnswerDTO a = new QuAnswerDTO();
            String aIsRightCn = item.getAIsRight();
            boolean aIsRight = false;
            if("是".equals(aIsRightCn)){
                aIsRight = true;
            }else if("否".equals(aIsRightCn)){
                aIsRight = false;
            }
            a.setIsRight(aIsRight);
            a.setContent(item.getAContent());
            a.setAnalysis(item.getAAnalysis());
            a.setId("");
            if("4".equals(item.getQuType())){
                a.setAnswerSort(i);
                i++;
            }
            list.add(a);
        }
        return list;
    }

    private List<QuAnswerDTO> processAnswerListFill(List<QuExportDTO> importList) {

        List<QuAnswerDTO> list = new ArrayList<>(16);
        for (QuExportDTO item : importList) {
            QuAnswerDTO a = new QuAnswerDTO();
            a.setIsRight(Boolean.TRUE);
            a.setContent(item.getAContent());
            a.setAnalysis(item.getAAnalysis());
            a.setId("");
            list.add(a);
        }
        return list;
    }

    /**
     * 校验题目信息
     *
     * @param qu
     * @param no
     * @throws Exception
     */
    public void checkData(QuDetailDTO qu, String no) {


        if (StringUtils.isEmpty(qu.getContent())) {
            throw new ServiceException(1, no + "题目内容不能为空！");
        }


        if (CollectionUtils.isEmpty(qu.getRepoIds())) {
            throw new ServiceException(1, no + "至少要选择一个题库！");
        }

        List<QuAnswerDTO> answers = qu.getAnswerList();


            if (CollectionUtils.isEmpty(answers)) {
                throw new ServiceException(1, no + "客观题至少要包含一个备选答案！");
            }


            int trueCount = 0;
            for (QuAnswerDTO a : answers) {

                if (a.getIsRight() == null) {
                    throw new ServiceException(1, no + "必须定义选项是否正确项！");
                }

                if (StringUtils.isEmpty(a.getContent())) {
                    throw new ServiceException(1, no + "选项内容不为空！");
                }

                if (a.getIsRight()) {
                    trueCount += 1;
                }
            }

            if (trueCount == 0 && qu.getQuType()!=4) {
                throw new ServiceException(1, no + "至少要包含一个正确项！");
            }


            //单选题
            if (qu.getQuType().equals(QuType.RADIO) && trueCount > 1) {
                throw new ServiceException(1, no + "单选题不能包含多个正确项！");
            }

    }
}
