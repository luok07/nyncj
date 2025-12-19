package com.zdww.agro.exam.modules.user.exam.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.ApiRest;
import com.zdww.agro.exam.core.api.controller.BaseController;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.exam.entity.Exam;
import com.zdww.agro.exam.modules.user.exam.dto.request.UserExamReqDTO;
import com.zdww.agro.exam.modules.user.exam.dto.response.UserExamRespDTO;
import com.zdww.agro.exam.modules.user.exam.entity.UserExam;
import com.zdww.agro.exam.modules.user.exam.service.UserExamService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
* <p>
* 考试记录控制器
* </p>
*
* @author ww
* @since 2020-09-21 15:13
*/
@Api(tags={"考试记录"})
@RestController
@RequestMapping("/exam/api/user/exam")
public class UserExamController extends BaseController {

    @Autowired
    private UserExamService baseService;


    /**
     * 分页查找
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "分页查找")
    @RequestMapping(value = "/paging", method = { RequestMethod.POST})
    public ApiRest<IPage<UserExamRespDTO>> paging(@RequestBody PagingReqDTO<UserExamReqDTO> reqDTO) {

        //分页查询并转换
        IPage<UserExamRespDTO> page = baseService.paging(reqDTO);

        return super.success(page);
    }


    /**
    * 分页查找
    * @param reqDTO
    * @return
    */
    @ApiOperation(value = "分页查找")
    @RequestMapping(value = "/my-paging", method = { RequestMethod.POST})
    public ApiRest<IPage<UserExamRespDTO>> MyPaging(@RequestBody PagingReqDTO<UserExamReqDTO> reqDTO) {

        //分页查询并转换
        IPage<UserExamRespDTO> page = baseService.myPaging(reqDTO);

        return super.success(page);
    }

    @ApiOperation(value = "考试设置编辑时校验是否已有人答题")
    @RequestMapping(value = "/checkIsIssue", method = { RequestMethod.GET})
    public ApiRest checkIsIssue(@RequestParam String examId) {
        QueryWrapper<UserExam> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(UserExam::getExamId, examId);
        return super.success(baseService.count(wrapper));
    }
}
