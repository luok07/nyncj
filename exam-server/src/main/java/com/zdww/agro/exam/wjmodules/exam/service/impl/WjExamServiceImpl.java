package com.zdww.agro.exam.wjmodules.exam.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.core.enums.JoinType;
import com.zdww.agro.exam.core.enums.OpenType;
import com.zdww.agro.exam.core.exception.ServiceException;
import com.zdww.agro.exam.core.utils.BeanMapper;
import com.zdww.agro.exam.modules.user.UserUtils;
import com.zdww.agro.exam.wjmodules.exam.dto.ExamDTO;
import com.zdww.agro.exam.wjmodules.exam.dto.ExamRepoDTO;
import com.zdww.agro.exam.wjmodules.exam.dto.ext.ExamRepoExtDTO;
import com.zdww.agro.exam.wjmodules.exam.dto.request.ExamSaveReqDTO;
import com.zdww.agro.exam.wjmodules.exam.dto.response.ExamOnlineRespDTO;
import com.zdww.agro.exam.wjmodules.exam.dto.response.ExamReviewRespDTO;
import com.zdww.agro.exam.wjmodules.exam.entity.Exam;
import com.zdww.agro.exam.wjmodules.exam.entity.ExamDepart;
import com.zdww.agro.exam.wjmodules.exam.mapper.WjExamMapper;
import com.zdww.agro.exam.wjmodules.exam.service.WjExamDepartService;
import com.zdww.agro.exam.wjmodules.exam.service.WjExamRepoService;
import com.zdww.agro.exam.wjmodules.exam.service.WjExamService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* <p>
* 考试业务实现类
* </p>
*
* @author lsp
* @since 2020-07-25 16:18
*/
@Service
public class WjExamServiceImpl extends ServiceImpl<WjExamMapper, Exam> implements WjExamService {


    @Autowired
    private WjExamRepoService examRepoService;

    @Autowired
    private WjExamDepartService examDepartService;

    @Override
    public void save(ExamSaveReqDTO reqDTO) {
        //todo lsp 保存配置好的问卷逻辑，涉及用户权限问题

        // ID
        String id = reqDTO.getId();

        if(StringUtils.isBlank(id)){
            id = IdWorker.getIdStr();
        }

        //复制参数
        Exam entity = new Exam();

        // 计算分值
        //this.calcScore(reqDTO);


        // 复制基本数据
        BeanMapper.copy(reqDTO, entity);
        entity.setId(id);

        // 修复状态
//        if (reqDTO.getTimeLimit()!=null
//                && !reqDTO.getTimeLimit()
//                && reqDTO.getState()!=null
//                && reqDTO.getState() == 2) {
//            entity.setState(0);
//        } else {
//            entity.setState(reqDTO.getState());
//        }
        entity.setState(0);
        // 题库组卷
        if(JoinType.REPO_JOIN.equals(reqDTO.getJoinType())){
            try {
                examRepoService.saveAll(id, reqDTO.getRepoList());
            }catch (DuplicateKeyException e){
                throw new ServiceException(1, "不能选择重复的题库！");
            }
        }

        // 开放的部门
        if(OpenType.DEPT_OPEN.equals(reqDTO.getOpenType())){
            examDepartService.saveAll(id, reqDTO.getDepartIds());
        }else{
            //编辑时原来选择部门开放，现在选择完全开放，将部门删掉
            QueryWrapper<ExamDepart> wrapper = new QueryWrapper<>();
            wrapper.lambda().eq(ExamDepart::getExamId, id);
            examDepartService.remove(wrapper);
        }



        this.saveOrUpdate(entity);

    }

    @Override
    public ExamSaveReqDTO findDetail(String id) {
        ExamSaveReqDTO respDTO = new ExamSaveReqDTO();
        Exam exam = this.getById(id);
        BeanMapper.copy(exam, respDTO);

        // 考试部门
        List<String> departIds = examDepartService.listByExam(id);
        respDTO.setDepartIds(departIds);

        // 题库
        List<ExamRepoExtDTO> repos = examRepoService.listByExam(id);
        respDTO.setRepoList(repos);

        return respDTO;
    }

    @Override
    public ExamDTO findById(String id) {
        ExamDTO respDTO = new ExamDTO();
        Exam exam = this.getById(id);
        if(exam != null){
            BeanMapper.copy(exam, respDTO);
            return respDTO;
        }else {
            return null;
        }
    }

    @Override
    public IPage<ExamDTO> paging(PagingReqDTO<ExamDTO> reqDTO) {

        //创建分页对象
        Page page = new Page(reqDTO.getCurrent(), reqDTO.getSize());

        //转换结果
        IPage<ExamDTO> pageData = baseMapper.paging(page, reqDTO.getParams());
        return pageData;
     }

    @Override
    public IPage<ExamOnlineRespDTO> onlinePaging(PagingReqDTO<ExamDTO> reqDTO) {
        reqDTO.setUserId(UserUtils.getUserId());
        // 创建分页对象
        Page page = new Page(reqDTO.getCurrent(), reqDTO.getSize());

        // 查找分页
        IPage<ExamOnlineRespDTO> pageData = baseMapper.online(page, reqDTO);

        return pageData;
    }

    @Override
    public IPage<ExamReviewRespDTO> reviewPaging(PagingReqDTO<ExamDTO> reqDTO) {
        // 创建分页对象
        Page page = new Page(reqDTO.getCurrent(), reqDTO.getSize());

        // 查找分页
        IPage<ExamReviewRespDTO> pageData = baseMapper.reviewPaging(page, reqDTO.getParams());

        return pageData;
    }


    /**
     * 计算分值
     * @param reqDTO
     */
    private void calcScore(ExamSaveReqDTO reqDTO){

        // 主观题分数
        int objScore = 0;

        // 题库组卷
        if(JoinType.REPO_JOIN.equals(reqDTO.getJoinType())){
            List<ExamRepoExtDTO> repoList = reqDTO.getRepoList();

            for(ExamRepoDTO item: repoList){
                if(item.getRadioCount()!=null
                        && item.getRadioCount()>0
                        && item.getRadioScore()!=null
                        && item.getRadioScore()>0){
                    objScore+=item.getRadioCount()*item.getRadioScore();
                }
                if(item.getMultiCount()!=null
                        && item.getMultiCount()>0
                        && item.getMultiScore()!=null
                        && item.getMultiScore()>0){
                    objScore+=item.getMultiCount()*item.getMultiScore();
                }
                if(item.getJudgeCount()!=null
                        && item.getJudgeCount()>0
                        && item.getJudgeScore()!=null
                        && item.getJudgeScore()>0){
                    objScore+=item.getJudgeCount()*item.getJudgeScore();
                }
                if(item.getBlankCount()!=null
                        && item.getBlankCount()>0
                        && item.getBlankScore()!=null
                        && item.getBlankScore()>0){
                    objScore+=item.getBlankCount()*item.getBlankScore();
                }
                if(item.getSaqCount()!=null
                        && item.getSaqCount()>0
                        && item.getSaqScore()!=null
                        && item.getSaqScore()>0){
                    objScore+=item.getSaqCount()*item.getSaqScore();
                }
            }
        }


        reqDTO.setTotalScore(objScore);
    }

}
