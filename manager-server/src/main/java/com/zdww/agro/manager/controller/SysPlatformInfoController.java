package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.model.SysArea;
import com.zdww.agro.manager.model.SysPlatformInfo;
import com.zdww.agro.manager.service.SysPlatformInfoService;
import com.zdww.agro.manager.utils.Contants;
import com.zdww.agro.manager.utils.TimeHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据资源管理 - 系统管理 - 平台管理
 *
 * @author xuxl
 */
@RestController
public class SysPlatformInfoController {
    private Logger logger = LoggerFactory.getLogger(SysPlatformInfoController.class);

    @Autowired
    private SysPlatformInfoService sysPlatformInfoService;

    /**
     * 分页查询平台表数据
     *
     * @param
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/platform/list")
    public PageResult platformInfoList(int pageSize, int page) throws Exception {
        PageResult pageResult = new PageResult();
        try {
            pageResult.setData(sysPlatformInfoService.getAll());
            pageResult.setTotalCount(sysPlatformInfoService.getAll().size());
        } catch (Exception e) {
            logger.error("分页查询platformInfo表数据异常" + e.getMessage());
        }
        return pageResult;
    }

    /**
     * 获取区域信息
     *
     * @return 、
     */
    @GetMapping("/platform/getPlatformAreaByCode")
    public SysArea getPlatformAreaByCode(String code) {
        return sysPlatformInfoService.getPlatformAreaByCode(code);
    }

    /**
     * 获取部门信息
     *
     * @return 、
     */
    @GetMapping("/platform/getPlatformById")
    public Map<String, Object> getPlatformById(String id) {
        Map result = new HashMap<String, Object>(16);
        SysPlatformInfo platform = sysPlatformInfoService.getPlatformById(id);
        if (platform != null) {
            result.put("data", platform);
            result.put("msg", "获取成功");
        } else {
            result.put("msg", "获取失败");
        }
        return result;
    }

    /***
     * 通过平台Id获取平台树
     * @param parentId
     * @return
     */
    @GetMapping("/platform/getChildren")
    public List<SysPlatformInfo> getChildren(String parentId) {
        return sysPlatformInfoService.getPlatformTree(parentId);
    }

    /***
     * 通过平台Id获取平台树
     * @param parentId
     * @return
     */
    @GetMapping("/platform/getAreaChildren")
    public List<SysArea> getAreaChildren(String parentId) {
        return sysPlatformInfoService.getAreaChildren(parentId);
    }

    /***
     * 更新保存平台信息
     * @param sysPlatformInfo
     */
    @PostMapping("/platform/update")
    public int update(@RequestBody SysPlatformInfo sysPlatformInfo) {
        return sysPlatformInfoService.updatePlatform(sysPlatformInfo);
    }

    /***
     * 插入平台信息
     */
    @PostMapping("/platform/insert")
    public SysPlatformInfo insert(@RequestBody SysPlatformInfo sysPlatformInfo) {
        SysPlatformInfo platform = sysPlatformInfoService.getPlatformById(sysPlatformInfo.getParentId());
        String platformType = platform.getPlatformType();
        if (!Contants.PLATFORMINFO_TYPE.equals(platformType) || platformType==null){
            sysPlatformInfo.setCreateTime(TimeHelper.getCurrentTime());
            return sysPlatformInfoService.insertPlatform(sysPlatformInfo);
        }else {
            return null;
        }

    }

    /**
     * 删除平台信息
     *
     * @param id
     * @return
     */
    @GetMapping("/platform/delete")
    public int delete(String id) {
        return sysPlatformInfoService.deletePlatform(id);
    }

    /**
     * 获取平台授权树的数据
     *
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/platform/getTree")
    public List<Map<String, Object>> getTree(String category) throws Exception {
        return sysPlatformInfoService.getTree(category);
    }

    /**
     * 获取行政区划树的数据
     *
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/platform/getAreaTree")
    public List<Map<String, Object>> getAreaTree() throws Exception {
        return sysPlatformInfoService.getAreaTree();
    }


    /**
     * 判断平台是否与其他功能有关联
     *
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/platform/hasRelate")
    public boolean hasRelate(String platId) throws Exception {
        return sysPlatformInfoService.hasRelate(platId);
    }

    /***
     *@description 目录重复性校验
     *@author xqlu
     *@modify
     *@date 2018-5-10
     *@param
     *@return int
     */
    @PostMapping("/platform/isUnique")
    public Map<String, Object> isUnique(@RequestBody SysPlatformInfo sysPlatformInfo) {
        Map<String, Object> result = new HashMap<>(16);
        try {
            boolean isUnique = sysPlatformInfoService.isUnique(sysPlatformInfo.getPlatformId(), sysPlatformInfo.getPlatformName(),sysPlatformInfo.getParentId());
            if (isUnique) {
                result.put("msg", "验证通过");
            } else {
                result.put("msg", "名称重复");
            }
        } catch (Exception e) {
            logger.error("校验目录数据异常" + e.getMessage());
            result.put("msg", "系统异常");
        }
        return result;
    }

}
