package com.zdww.agro.fileCenter.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.zdww.agro.fileCenter.core.BaseController;
import com.zdww.agro.fileCenter.core.utils.AjaxResult;
import com.zdww.agro.fileCenter.core.utils.TableDataInfo;
import com.zdww.agro.fileCenter.entity.FileQuota;
import com.zdww.agro.fileCenter.service.IFileQuotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/**
 * 文件配额管理Controller
 * 
 * @author tiancy
 * @date 2021-07-23
 */
@RestController
@RequestMapping("/fileQuota")
public class FileQuotaController extends BaseController
{
    @Autowired
    private IFileQuotaService fileQuotaService;

    /**
     * 查询文件配额管理列表
     */
    @GetMapping("/list")
    public TableDataInfo list(FileQuota fileQuota)
    {
        startPage();
        List<FileQuota> list = fileQuotaService.selectFileQuotaList(fileQuota);
        return getDataTable(list);
    }

    /**
     * 获取文件配额管理详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(fileQuotaService.selectFileQuotaById(id));
    }

    /**
     * 新增文件配额管理
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody FileQuota fileQuota)
    {
        fileQuota.setSurplus(fileQuota.getTotalCapacity());
        fileQuota.setUsedQuantity((long)0);
        return toAjax(fileQuotaService.insertFileQuota(fileQuota));
    }

    /**
     * 修改文件配额管理
     */
    @PutMapping("/edit")
    public AjaxResult edit(@RequestBody FileQuota fileQuota)
    {
        fileQuota.setSurplus(fileQuota.getTotalCapacity()-fileQuota.getUsedQuantity());
        return toAjax(fileQuotaService.updateFileQuota(fileQuota));
    }

    /**
     * 删除文件配额管理
     */
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(fileQuotaService.deleteFileQuotaByIds(ids));
    }


    /**
     * 新增多数据源管理
     */
    @GetMapping("/remove/{id}")
    @ResponseBody
    public Map<String,Object> remove(@PathVariable("id") Long id)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        int row =fileQuotaService.deleteFileQuotaById(id);
        if(row>0){
            j.put("code",0);
            j.put("msg","删除成功");
        }else{
            j.put("code",1);
            j.put("msg","删除失败");
        }

        return j;
    }


    /**
     * 新增多数据源管理
     */
    @GetMapping("/getFileQuotaById/{id}")
    @ResponseBody
    public Map<String,Object> getFileQuotaById(@PathVariable("id") Long id)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        FileQuota fileQuota =fileQuotaService.selectFileQuotaById(id);
        if (fileQuota!=null){
            j.put("fileQuota",fileQuota);
            j.put("code",0);
        }else{
            j.put("code",1);
        }

        return j;
    }

}
