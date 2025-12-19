package com.zdww.agro.bi.core.controller;


import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.common.LogAnnotation;
import com.zdww.agro.bi.core.dto.DashboardDTO;
import com.zdww.agro.bi.core.dto.ShareToUserDTO;
import com.zdww.agro.bi.core.service.DashboardService;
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

/**
 * 仪表盘 视图接口 实现类
 *
 */
@RestController
@Tag(name="仪表盘管理API")
@RequestMapping(path = "/easysight/biz/v1/dashboard")
public class DashboardController extends BaseController {

    @Resource
    private DashboardService dashboardService;

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘管理", operation = "创建仪表盘")
    @Operation(summary = "创建仪表盘")
    @PostMapping(path = "/create")
    public ResultEntity create(@RequestBody @Valid DashboardDTO dashboard, NativeWebRequest webRequest){
        DashboardVO dashboardVO = null;
        try{
            dashboardVO = dashboardService.create(dashboard,webRequest);
            System.out.println(dashboardVO.toString());
        }catch (BusinessException b){
            return returnFail(b.getMessage());
        }
        return returnSuccess(dashboardVO);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘管理", operation = "修改仪表盘")
    @Operation(summary = "修改仪表盘")
    @PostMapping(path = "/update")
    public ResultEntity update(@RequestBody DashboardDTO dashboard,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(dashboardService.update(dashboard,webRequest));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘管理", operation = "修改仪表盘状态")
    @Operation(summary = "修改仪表盘状态")
    @PostMapping(path = "/update/status")
    public ResultEntity updateStatus(Long id, Integer status) {
        return returnSuccess(dashboardService.updateStatus(id, status));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘管理", operation = "删除仪表盘")
    @Operation(summary = "删除仪表盘")
    @Parameter(name = "id", description = "仪表盘id")
    @DeleteMapping(value = "/del/{id}")
    public ResultEntity del(@PathVariable("id") Long id,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(dashboardService.del(id,webRequest));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘管理", operation = "逻辑删除仪表盘")
    @Operation(summary = "逻辑删除仪表盘")
    @Parameter(name = "id", description = "仪表盘id")
    @DeleteMapping(value = "/logicDel/{id}")
    public ResultEntity logicDel(@PathVariable("id") Long id,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(dashboardService.logicDel(id,webRequest));
    }

    @Operation(summary = "通过主键查找仪表盘")
    @Parameter(name = "id", description = "仪表盘id")
    @GetMapping(value = "/find/{id}")
    public ResultEntity find(@PathVariable("id") Long id) throws BusinessException {
        return returnSuccess(dashboardService.findByKey(id));
    }

    @Operation(summary = "通过key查找仪表盘")
    @GetMapping(path = "/open/findByKey")
    public ResultEntity findByKey(String key) throws BusinessException {
        DashboardVO dashboardVO = dashboardService.findByKey(key);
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
    public ResultEntity findAll(String name, Long projectId, String userId, Integer status, Boolean del,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(dashboardService.findList(name, projectId, userId, status, del,false));
    }

    @Operation(summary = "分页查找仪表盘")
    @GetMapping(path = "/page")
    public ResultEntity page(Integer page, Integer size, String name, Long projectId, Date startTime, Date endTime, String userId, Integer status, Boolean del) {
        return returnSuccess(dashboardService.findPage(page, size, name, projectId, startTime, endTime, userId, status, del,null,null,false));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘管理", operation = "分享仪表盘")
    @Operation(summary = "分享仪表盘")
    @PostMapping(path = "/share")
    public ResultEntity share(@RequestBody ShareToUserDTO shareToUser) {
        return returnSuccess(null);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘管理", operation = "保存为模板")
    @Operation(summary = "保存为模板")
    @PostMapping(path = "/saveAsModel")
    public ResultEntity saveAsModel(Long id, Long industryId, String modelName,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(dashboardService.saveAsModel(id, industryId, modelName,webRequest));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘管理", operation = "发布仪表盘")
    @Operation(summary = "发布")
    @PostMapping(path = "/publish")
    public ResultEntity publish(Long id,Date startTime, Date endTime,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(dashboardService.publish(id,startTime,endTime));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘管理", operation = "切换版本")
    @Operation(summary = "切换版本,之前未发布的修改将会丢失")
    @PostMapping(path = "/switchVersion")
    public ResultEntity switchVersion(Long id, Long releaseId,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(dashboardService.switchVersion(id,releaseId));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘管理", operation = "仪表盘下线")
    @Operation(summary = "下线")
    @PostMapping(path = "/offline")
    public ResultEntity offline(Long id) {
        dashboardService.down(id);
        return returnSuccess(true);
    }
}
