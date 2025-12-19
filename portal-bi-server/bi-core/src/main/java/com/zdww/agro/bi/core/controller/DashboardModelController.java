package com.zdww.agro.bi.core.controller;


import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.common.LogAnnotation;
import com.zdww.agro.bi.core.dto.DashboardDTO;
import com.zdww.agro.bi.core.dto.ShareToUserDTO;
import com.zdww.agro.bi.core.service.DashboardModelService;
import com.zdww.agro.bi.core.vo.DashboardVO;
import com.zdww.agro.bi.core.vo.ResultEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;

/**
 * 仪表盘模板 视图接口 实现类
 *
 */
@RestController
@Tag(name="仪表盘管理API")
@RequestMapping(path = "/easysight/biz/v1/dashboardModel")
public class DashboardModelController extends BaseController {

    @Resource
    private DashboardModelService dashboardModelService;

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "模板管理", operation = "创建模板")
    @Operation(summary = "创建仪表盘")
    @PostMapping(path = "/create")
    public ResultEntity create(@RequestBody @Valid DashboardDTO dashboardModel, NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(dashboardModelService.create(dashboardModel,webRequest));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "模板管理", operation = "更新模板")
    @Operation(summary = "修改仪表盘")
    @PostMapping(path = "/update")
    public ResultEntity update(@RequestBody DashboardDTO dashboardModel,NativeWebRequest webRequest) throws BusinessException {
        Objects.requireNonNull(dashboardModel.getId(),"仪表盘id不能为空");
        return returnSuccess(dashboardModelService.update(dashboardModel,webRequest));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "模板管理", operation = "创建模板")
    @Operation(summary = "修改仪表盘状态")
    @PostMapping(path = "/update/status")
    public ResultEntity updateStatus(Long id, Integer status) {
        return returnSuccess(dashboardModelService.updateStatus(id, status));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "模板管理", operation = "删除模板")
    @Operation(summary = "删除仪表盘")
    @Parameter(name = "id", description = "仪表盘id")
    @DeleteMapping(value = "/del/{id}")
    public ResultEntity del(@PathVariable("id") Long id,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(dashboardModelService.del(id,webRequest));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "模板管理", operation = "逻辑删除模板")
    @Operation(summary = "逻辑删除仪表盘")
    @Parameter(name = "id", description = "仪表盘id")
    @DeleteMapping(value = "/logicDel/{id}")
    public ResultEntity logicDel(@PathVariable("id") Long id,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(dashboardModelService.logicDel(id,webRequest));
    }

    @Operation(summary = "通过主键查找仪表盘")
    @Parameter(name = "id", description = "仪表盘id")
    @GetMapping(value = "/find/{id}")
    public ResultEntity find(@PathVariable("id") Long id) throws BusinessException {
        return returnSuccess(dashboardModelService.findById(id));
    }

    @Operation(summary = "通过key查找仪表盘")
    @GetMapping(path = "/open/findByKey")
    public ResultEntity findByKey(String key) throws BusinessException {
        DashboardVO dashboardVO = dashboardModelService.findByKey(key);
        if(dashboardVO.getIsPublish() !=null && dashboardVO.getIsPublish()){
            if(dashboardVO.getStartTime().compareTo(LocalDateTime.now())>0){
                return returnFail("仪表盘发布生效时间未到："+dashboardVO.getStartTime());
            }
            if(dashboardVO.getEndTime().compareTo(LocalDateTime.now())<=0){
                return returnFail("仪表盘发布已过期："+dashboardVO.getEndTime());
            }
            return returnSuccess(dashboardVO);
        }
        return returnFail("未发布");
    }

    @Operation(summary = "查找仪表盘列表")
    @GetMapping(path = "/findAll")
    public ResultEntity findAll(Long industryId, String name,Integer status, Boolean isPublic,NativeWebRequest webRequest) {
        return returnSuccess(dashboardModelService.findList(industryId, name,status, isPublic,null,null,webRequest));
    }

    @Operation(summary = "分页查找仪表盘")
    @GetMapping(path = "/page")
    public ResultEntity page(Integer page, Integer size, Long industryId, String name, Date startTime, Date endTime,Integer status, Boolean isPublic,NativeWebRequest webRequest) {
        return returnSuccess(dashboardModelService.findPage(page, size, industryId, name, startTime, endTime,status,isPublic,webRequest));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "模板管理", operation = "分享模板")
    @Operation(summary = "分享仪表盘")
    @PostMapping(path = "/share")
    public ResultEntity share(ShareToUserDTO shareToUser) {
        return returnSuccess(null);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "模板管理", operation = "发布模板")
    @Operation(summary = "发布")
    @PostMapping(path = "/publish")
    public ResultEntity publish(Long id) throws BusinessException {
        return returnSuccess(dashboardModelService.publish(id));
    }

}
