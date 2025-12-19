package com.zdww.agro.exam.modules.user.mark.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.ApiRest;
import com.zdww.agro.exam.core.api.controller.BaseController;
import com.zdww.agro.exam.core.api.dto.BaseIdRespDTO;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.paper.dto.response.ExamResultRespDTO;
import com.zdww.agro.exam.modules.paper.entity.Paper;
import com.zdww.agro.exam.modules.user.mark.dto.request.UserMarkReqDTO;
import com.zdww.agro.exam.modules.user.mark.dto.response.UserMarkRespDTO;
import com.zdww.agro.exam.modules.user.mark.service.UserMarkService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
* <p>
* 考试试卷评阅器
* </p>
*
* @author lkw
* @since 2023-04-21 11:00
*/
@Api(tags={"试题审阅"})
@RestController
@RequestMapping("/exam/api/user/mark")
public class UserMarkController extends BaseController {

    @Autowired
    private UserMarkService baseService;


    /**
    * 分页查找评阅试题
    * @param reqDTO
    * @return
    */
    @ApiOperation(value = "分页查找评阅试题")
    @RequestMapping(value = "/my-paging", method = { RequestMethod.POST})
    public ApiRest<IPage<UserMarkRespDTO>> MyPaging(@RequestBody PagingReqDTO<UserMarkReqDTO> reqDTO) {

        //分页查询并转换
        IPage<UserMarkRespDTO> page = baseService.myPaging(reqDTO);

        return super.success(page);
    }

    /**
     * 分页查找
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "分页查找下一级评阅试题")
    @RequestMapping(value = "/markList", method = { RequestMethod.POST})
    public ApiRest<IPage<Paper>> markList(@RequestBody PagingReqDTO<Paper> reqDTO) {

        //分页查询并转换
        IPage<Paper> page = baseService.markList(reqDTO);

        return super.success(page);
    }

    /**
     * 保存问卷
     *
     * @param examResultRespDTO
     * @return
     */
    @ApiOperation(value = "保存问卷")
    @RequestMapping(value = "/handMarkSave", method = { RequestMethod.POST})
    public ApiRest<BaseIdRespDTO> handMarkSave(@RequestBody ExamResultRespDTO examResultRespDTO) {
        baseService.handMarkSave(examResultRespDTO);
        return super.success();
    }

}
