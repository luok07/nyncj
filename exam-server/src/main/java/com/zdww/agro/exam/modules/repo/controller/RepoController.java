package com.zdww.agro.exam.modules.repo.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.ApiRest;
import com.zdww.agro.exam.core.api.controller.BaseController;
import com.zdww.agro.exam.core.api.dto.BaseIdReqDTO;
import com.zdww.agro.exam.core.api.dto.BaseIdsReqDTO;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.core.utils.BeanMapper;
import com.zdww.agro.exam.modules.qu.dto.request.QuRepoBatchReqDTO;
import com.zdww.agro.exam.modules.qu.entity.QuRepo;
import com.zdww.agro.exam.modules.qu.service.QuRepoService;
import com.zdww.agro.exam.modules.repo.dto.RepoDTO;
import com.zdww.agro.exam.modules.repo.dto.response.RepoRespDTO;
import com.zdww.agro.exam.modules.repo.entity.Repo;
import com.zdww.agro.exam.modules.repo.service.RepoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
* <p>
* 题库控制器
* </p>
*
* @author ww
* @since 2020-05-25 13:25
*/
@Api(tags={"题库"})
@RestController
@RequestMapping("/exam/api/repo")
public class RepoController extends BaseController {

    @Autowired
    private RepoService baseService;

    @Autowired
    private QuRepoService quRepoService;

    /**
    * 添加或修改
    * @param reqDTO
    * @return
    */
    @ApiOperation(value = "添加或修改")
    @RequestMapping(value = "/save", method = { RequestMethod.POST})
    public ApiRest save(@RequestBody RepoDTO reqDTO) {
        baseService.save(reqDTO);
        return super.success();
    }

    /**
     * 题库名称重复性校验
     * @return
     */
    @ApiOperation(value = "题库名称重复性校验")
    @RequestMapping(value = "/check", method = { RequestMethod.POST})
    public List<String> check() {
        //分页查询并转换
        List<String> page = baseService.check();

        return page;
    }

    /**
    * 批量删除
    * @param reqDTO
    * @return
    */
    @ApiOperation(value = "批量删除")
    @RequestMapping(value = "/delete", method = { RequestMethod.POST})
    public ApiRest edit(@RequestBody BaseIdsReqDTO reqDTO) {
        //根据ID删除
        List<String> deleteIds = new ArrayList<>();
        List<String> repoNameList = new ArrayList<>();
        String repoName = "";
        List<String> repoIds = reqDTO.getIds();
        for(String id : repoIds){
            QueryWrapper<QuRepo> wrapper = new QueryWrapper<>();
            wrapper.lambda().eq(QuRepo::getRepoId, id);
            List<QuRepo> quRepoList = quRepoService.list(wrapper);
            if(CollectionUtils.isEmpty(quRepoList)){
                deleteIds.add(id);
            }else{
                Repo repo = baseService.getById(id);
                if(repo != null){
                    repoNameList.add(repo.getTitle());
                }
            }
        }
        if(!CollectionUtils.isEmpty(deleteIds)){
//            baseService.removeByIds(deleteIds);
            baseService.deleteByRepoIds(deleteIds);
        }
        if(!CollectionUtils.isEmpty(repoNameList)){
            repoName = StringUtils.join(repoNameList," ,");
            repoName = "题库：" + repoName + "下有试题，不能删除";
        }
        return super.success(repoName);
    }

    /**
    * 查找详情
    * @param reqDTO
    * @return
    */
    @ApiOperation(value = "查找详情")
    @RequestMapping(value = "/detail", method = { RequestMethod.POST})
    public ApiRest<RepoDTO> find(@RequestBody BaseIdReqDTO reqDTO) {
        Repo entity = baseService.getById(reqDTO.getId());
        RepoDTO dto = new RepoDTO();
        BeanUtils.copyProperties(entity, dto);
        return super.success(dto);
    }

    /**
    * 分页查找
    * @param reqDTO
    * @return
    */
    @ApiOperation(value = "分页查找")
    @RequestMapping(value = "/paging", method = { RequestMethod.POST})
    public ApiRest<IPage<RepoRespDTO>> paging(@RequestBody PagingReqDTO<RepoDTO> reqDTO) {

        //分页查询并转换
        IPage<RepoRespDTO> page = baseService.paging(reqDTO);

        return super.success(page);
    }

    /**
     * 批量操作
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "批量操作", notes = "批量加入或从题库移除")
    @RequestMapping(value = "/batch-action", method = { RequestMethod.POST})
    public ApiRest paging(@RequestBody QuRepoBatchReqDTO reqDTO) {

        //分页查询并转换
        quRepoService.batchAction(reqDTO);
        return super.success();
    }

    /**
     * 查找列表，每次最多返回200条数据
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "查找列表")
    @RequestMapping(value = "/list", method = { RequestMethod.POST})
    public ApiRest<List<RepoDTO>> list(@RequestBody RepoDTO reqDTO) {

        //分页查询并转换
        QueryWrapper<Repo> wrapper = new QueryWrapper<>();

        //转换并返回
        List<Repo> list = baseService.list(wrapper);

        //转换数据
        List<RepoDTO> dtoList = BeanMapper.mapList(list, RepoDTO.class);

        return super.success(dtoList);
    }

    @ApiOperation(value = "重复名称查询")
    @RequestMapping(value = "/duplicateNameCheck", method = { RequestMethod.POST})
    public ApiRest<List<RepoDTO>> duplicateNameCheck(@RequestBody RepoDTO reqDTO) {

        //分页查询并转换
        QueryWrapper<Repo> wrapper = new QueryWrapper<>();
        if(!StringUtils.isBlank(reqDTO.getId())){
            wrapper.eq("id", reqDTO.getId());
        }
        if(!StringUtils.isBlank(reqDTO.getTitle())){
            wrapper.eq("title", reqDTO.getTitle());
        }
        //转换并返回
        List<Repo> list = baseService.list(wrapper);

        //转换数据
        List<RepoDTO> dtoList = BeanMapper.mapList(list, RepoDTO.class);

        return super.success(dtoList);
    }

    @ApiOperation(value = "刷新题库题型统计")
    @RequestMapping(value = "/refreshRepoStatistic", method = { RequestMethod.POST})
    public ApiRest<String> refreshRepoStatistic(@RequestBody RepoDTO reqDTO) {
        if(!StringUtils.isBlank(reqDTO.getId())){
            baseService.refreshStat(reqDTO.getId());
        }
        return super.success("刷新题库题型统计数据");
    }

}
