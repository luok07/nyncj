package com.zdww.agro.manager.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zdww.agro.manager.dto.FormParamDTO;
import com.zdww.agro.manager.dto.JsonResponse;
import com.zdww.agro.manager.dto.ProcessListDTO;
import com.zdww.agro.manager.mapper.ExampleMapper;
import com.zdww.agro.manager.service.ExampleService;
import com.zdww.agro.manager.vo.ExampleVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月18日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Controller
public class ExampleServiceImpl implements ExampleService {

    @Autowired
    private ExampleMapper exampleMapper;

    @Override
    public JsonResponse<List<ProcessListDTO>> getLaunch(ExampleVo exampleVo) {
        PageHelper.startPage(exampleVo.getPageNo(), exampleVo.getPageSize());
        exampleVo.setQuery("%"+exampleVo.getQuery()+"%");
        List<ProcessListDTO> launch = exampleMapper.getLaunch(exampleVo);
        PageInfo<ProcessListDTO> pageInfo = new PageInfo<>(launch);
        setParam(pageInfo.getList());
        return JsonResponse.ok(pageInfo.getList(),pageInfo.getTotal());
    }
    private void setParam(List<ProcessListDTO> result){
        for(ProcessListDTO p:result){
            if(p.getJsonParam()==null||"".equals(p.getJsonParam())){
                continue;
            }
            List<FormParamDTO> formParamDTOS = JSONObject.parseArray(p.getJsonParam(), FormParamDTO.class);
            p.setJsonObject(formParamDTOS);
            p.setJsonParam("");
        }
    }
    @Override
    public JsonResponse<List<ProcessListDTO>> getPending(ExampleVo exampleVo) {
        PageHelper.startPage(exampleVo.getPageNo(), exampleVo.getPageSize());
        exampleVo.setSourceName("%"+exampleVo.getSourceName()+"%");
        exampleVo.setProcessName("%"+exampleVo.getProcessName()+"%");
        List<ProcessListDTO> launch = exampleMapper.getPending(exampleVo);
        PageInfo<ProcessListDTO> pageInfo = new PageInfo<>(launch);
        setParam(pageInfo.getList());
        return JsonResponse.ok(pageInfo.getList(),pageInfo.getTotal());
    }

    @Override
    public JsonResponse<List<ProcessListDTO>> getCompleted(ExampleVo exampleVo) {
        PageHelper.startPage(exampleVo.getPageNo(), exampleVo.getPageSize());
        exampleVo.setSourceName("%"+exampleVo.getSourceName()+"%");
        exampleVo.setProcessName("%"+exampleVo.getProcessName()+"%");
        List<ProcessListDTO> launch = exampleMapper.getCompleted(exampleVo);
        PageInfo<ProcessListDTO> pageInfo = new PageInfo<>(launch);
        setParam(pageInfo.getList());
        return JsonResponse.ok(pageInfo.getList(),pageInfo.getTotal());
    }
}
