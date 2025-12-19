package com.zdww.agro.exam.wjmodules.paper.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.ApiRest;
import com.zdww.agro.exam.core.api.controller.BaseController;
import com.zdww.agro.exam.core.api.dto.BaseIdReqDTO;
import com.zdww.agro.exam.core.api.dto.BaseIdRespDTO;
import com.zdww.agro.exam.core.api.dto.BaseIdsReqDTO;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.core.utils.BeanMapper;
import com.zdww.agro.exam.modules.user.UserUtils;
import com.zdww.agro.exam.modules.user.exam.dto.request.UserExamReqDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.PaperDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.ext.PaperQuDetailDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.request.*;
import com.zdww.agro.exam.wjmodules.paper.dto.response.*;
import com.zdww.agro.exam.wjmodules.paper.entity.Paper;
import com.zdww.agro.exam.wjmodules.paper.entity.UserExam;
import com.zdww.agro.exam.wjmodules.paper.service.WjPaperService;
import com.zdww.agro.exam.wjmodules.paper.service.WjUserExamService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
* <p>
* 试卷控制器
* </p>
*
* @author lsp
* @since 2022-09-30 16:33
*/
@Api(tags={"试卷"})
@RestController
@RequestMapping("/wj/api/paper/paper")
public class WjPaperController extends BaseController {

    @Autowired
    private WjPaperService baseService;
    @Autowired
    private WjUserExamService wjUserExamService;
    /**
    * 添加或修改
    * @param reqDTO
    * @return
    */
    @ApiOperation(value = "添加或修改")
    @RequestMapping(value = "/save", method = { RequestMethod.POST})
    public ApiRest<BaseIdRespDTO> save(@RequestBody PaperDTO reqDTO) {
        //复制参数
        Paper entity = new Paper();
        BeanMapper.copy(reqDTO, entity);
        baseService.saveOrUpdate(entity);
        return super.success(new BaseIdRespDTO(entity.getId()));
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
        baseService.removeByIds(reqDTO.getIds());
        return super.success();
    }

    /**
    * 查找详情
    * @param reqDTO
    * @return
    */
    @ApiOperation(value = "查找详情")
    @RequestMapping(value = "/detail", method = { RequestMethod.POST})
    public ApiRest<PaperDTO> find(@RequestBody BaseIdReqDTO reqDTO) {
        Paper entity = baseService.getById(reqDTO.getId());
        PaperDTO dto = new PaperDTO();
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
    public ApiRest<IPage<PaperListRespDTO>> paging(@RequestBody PagingReqDTO<PaperListReqDTO> reqDTO) {

        //分页查询并转换
        IPage<PaperListRespDTO> page = baseService.paging(reqDTO);

        return super.success(page);
    }



    /**
     * 创建试卷
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "创建试卷")
    @RequestMapping(value = "/create-paper", method = { RequestMethod.POST})
    public ApiRest<BaseIdRespDTO> save(@RequestBody PaperCreateReqDTO reqDTO) {
        //复制参数
        String paperId = baseService.createPaper(UserUtils.getUserId(), reqDTO.getExamId());
        return super.success(new BaseIdRespDTO(paperId));
    }

    @ApiOperation(value = "创建试卷")
    @RequestMapping(value = "/create-paper-new", method = { RequestMethod.POST})
    public ApiRest<BaseIdRespDTO> saveNew(@RequestBody PaperCreateReqNewDTO reqDTO) {
        //复制参数
        String paperId = baseService.createPaperNew(UserUtils.getUserId(), reqDTO);
        return super.success(new BaseIdRespDTO(paperId));
    }

    /**
     * 试卷详情
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "试卷详情")
    @RequestMapping(value = "/paper-detail", method = { RequestMethod.POST})
    public ApiRest<ExamDetailRespDTO> paperDetail(@RequestBody BaseIdReqDTO reqDTO) {
        ExamDetailRespDTO respDTO = baseService.paperDetail(reqDTO.getId());//paperId
        return super.success(respDTO);
    }


    /**
     * 填充答案
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "填充答案")
    @RequestMapping(value = "/fill-answer", method = { RequestMethod.POST})
    public ApiRest<PaperQuDetailDTO> fillAnswer(@RequestBody PaperAnswerDTO reqDTO) {
        //根据ID删除
        baseService.fillAnswer(reqDTO);
        return super.success();
    }


    /**
     * 交卷操作
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "交卷操作")
    @RequestMapping(value = "/hand-exam", method = { RequestMethod.POST})
    public ApiRest<PaperQuDetailDTO> handleExam(@RequestBody BaseIdReqDTO reqDTO) {
        //根据ID删除
        baseService.handExam(reqDTO.getId());
        return super.success();
    }


    /**
     * 试卷结果
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "试卷结果")
    @RequestMapping(value = "/paper-result", method = { RequestMethod.POST})
    public ApiRest<ExamResultRespDTO> paperResult(@RequestBody BaseIdReqDTO reqDTO) {
        ExamResultRespDTO respDTO = baseService.paperResult(reqDTO.getId());
        //ExamDetailRespDTO respDTO = baseService.paperDetail(reqDTO.getId());
        return super.success(respDTO);
    }


    /**
     * 检测用户有没有中断的考试
     * @return
     */
    @ApiOperation(value = "检测进行中的考试")
    @RequestMapping(value = "/check-process", method = { RequestMethod.POST})
    public ApiRest<PaperDTO> checkProcess() {
        //复制参数
        PaperDTO dto = baseService.checkProcess(UserUtils.getUserId());
        return super.success(dto);
    }

    /**
     * 分页查找
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "分页查找")
    @RequestMapping(value = "/usepaging", method = { RequestMethod.POST})
    public ApiRest<IPage<UserExamRespDTO>> usepaging(@RequestBody PagingReqDTO<UserExamReqDTO> reqDTO) {

        //分页查询并转换
        IPage<UserExamRespDTO> page = wjUserExamService.paging(reqDTO);

        return super.success(page);
    }

    /**
     * 试题详情
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "试题详情")
    @RequestMapping(value = "/qu-detail", method = { RequestMethod.POST})
    public ApiRest<PaperQuDetailDTO> quDetail(@RequestBody PaperQuQueryDTO reqDTO) {
        PaperQuDetailDTO respDTO = baseService.findQuDetail(reqDTO.getPaperId(), reqDTO.getQuId());
        return super.success(respDTO);
    }
    /**
     * 保存问卷
     *
     * @param userPageRespDTO
     * @return
     */
    @ApiOperation(value = "保存问卷")
    @RequestMapping(value = "/handPageSave", method = { RequestMethod.POST})
    public ApiRest<BaseIdRespDTO> handPageSave(@RequestBody UserPageRespDTO userPageRespDTO) {
        baseService.handPageSave(userPageRespDTO);
        return super.success();
    }


    /**
     * 分页查找已答问卷列表
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "分页查找已答问卷列表")
    @RequestMapping(value = "/my-paging", method = { RequestMethod.POST})
    public ApiRest<IPage<Paper>> MyPaging(@RequestBody PagingReqDTO<UserExamReqDTO> reqDTO) {

        //分页查询并转换
        IPage<Paper> page = baseService.myPaging(reqDTO);

        return super.success(page);
    }

    @ApiOperation(value = "问卷设置编辑时校验是否已有人答题")
    @RequestMapping(value = "/checkIsIssue", method = { RequestMethod.GET})
    public ApiRest checkIsIssue(@RequestParam String examId) {
        QueryWrapper<UserExam> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(UserExam::getExamId, examId);
        return super.success(wjUserExamService.count(wrapper));
    }
}
