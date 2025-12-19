package com.zdww.agro.manager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.zdww.agro.manager.dto.JsonResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.activiti.editor.constants.ModelDataJsonConstants;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.repository.Model;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月13日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Controller
@Slf4j
@Api(value = "页面控制", tags = {"页面控制"})
public class PageController {

    @Autowired
    private RepositoryService repositoryService;

    @Autowired
    private ObjectMapper objectMapper;

//    @ApiOperation(value = "创建模型", notes = "创建模型")
    @RequestMapping("/createModeler")
    @ResponseBody
    public JsonResponse<Object> createModeler(String name, String appId,String catgory) {
        Model model = doCreate(name, appId, catgory);
        return JsonResponse.ok(model.getId());
    }
//    @ApiOperation(value = "创建模型并跳转到页面", notes = "创建模型并跳转到页面")
    @RequestMapping("/create")
    public void create(HttpServletResponse response, String name,String appId,String catgory) throws IOException {
        Model model = doCreate(name, appId,catgory);
        response.sendRedirect("/editor?modelId="+ model.getId()+"&appId="+appId);
    }

    //	@ApiOperation(value = "跳转编辑器页面", notes = "跳转编辑器页面")
    @RequestMapping("/editor")
    public String editor(){
        return "modeler";
    }

    /**
     * 创建模型时完善ModelEditorSource
     * @param modelId
     */
    @SuppressWarnings("/deprecation")
    private void createObjectNode(String modelId){
        ObjectNode editorNode = objectMapper.createObjectNode();
        editorNode.put("id", "canvas");
        editorNode.put("resourceId", "canvas");
        ObjectNode stencilSetNode = objectMapper.createObjectNode();
        stencilSetNode.put("namespace","http://b3mn.org/stencilset/bpmn2.0#");
        editorNode.put("stencilset", stencilSetNode);
        try {
            repositoryService.addModelEditorSource(modelId,editorNode.toString().getBytes("utf-8"));
        } catch (UnsupportedEncodingException e) {
            log.error("创建模型时完善ModelEditorSource服务异常：{}",e);
        }
    }
    @ApiOperation(value = "获取当前执行节点的流程图页面", notes = "获取当前执行节点的流程图页面")
    @RequestMapping("/diagramPage/{processInstanceId}")
    public String diagramPage(@PathVariable("processInstanceId") String processInstanceId){
        return "diagramPage";
    }

    @ApiOperation(value = "根据部署id和资源名获取图片页面", notes = "根据部署id和资源名获取图片页面")
    @RequestMapping("/deploymentPicPage/{deploymentId}")
    public String deploymentPicPage(@PathVariable("deploymentId") String deploymentId){
        return "deploymentPicPage";
    }

    private Model doCreate(String name, String key,String catgory) {
        if(StringUtils.isEmpty(name)||StringUtils.isEmpty(key)){
            return null;
        }
        Model model = repositoryService.newModel();
        ObjectNode modelNode = objectMapper.createObjectNode();
        modelNode.put(ModelDataJsonConstants.MODEL_NAME, name);
        modelNode.put(ModelDataJsonConstants.MODEL_DESCRIPTION, "");
        modelNode.put(ModelDataJsonConstants.MODEL_REVISION, 1);
        modelNode.put("catgory", catgory);
        model.setName(name);
        model.setKey(key);
        model.setMetaInfo(modelNode.toString());
        model.setCategory(catgory);
        repositoryService.saveModel(model);
        createObjectNode(model.getId());
        return model;
    }
}
