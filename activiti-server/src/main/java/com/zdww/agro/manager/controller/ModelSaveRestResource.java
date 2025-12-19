package com.zdww.agro.manager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.zdww.agro.manager.service.ModelSaveService;
import com.zdww.agro.manager.service.ModelerService;
import com.zdww.agro.manager.vo.ModelVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.activiti.editor.constants.ModelDataJsonConstants;
import org.activiti.engine.ActivitiException;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.repository.Model;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * 流程信息入库
 * liuzhize 2019年3月7日下午3:32:32
 */
@RestController
@Slf4j
@Api(value = "模版", tags = {"模版"})
@RequestMapping("/service")
public class ModelSaveRestResource implements ModelDataJsonConstants {
  @Autowired
  private RepositoryService repositoryService;
  @Autowired
  private ObjectMapper objectMapper;
  @Resource
  private ModelSaveService modelSaveService;
  @Autowired
  private ModelerService modelerService;

  /**
   * 保存流程
   * @param modelId 模型ID
   */
  @PutMapping(value="/model/{modelId}/save")
  @ResponseStatus(value = HttpStatus.OK)
  public void saveModel(@PathVariable String modelId,ModelVo modelVo) {
    try {
      Model model = repositoryService.getModel(modelId);
      ObjectNode modelJson = (ObjectNode) objectMapper.readTree(model.getMetaInfo());
      modelJson.put(MODEL_NAME, modelVo.getName());
//      modelJson.put(MODEL_DESCRIPTION, description);
      model.setMetaInfo(modelJson.toString());
      model.setName(modelVo.getName());
      model.setCategory(modelVo.getCategory());
      model.setKey(modelVo.getKey());
      //保存第一个模版
      modelSaveService.saveModel(modelVo.getFormId(),modelId);
      //TODO 保存历史信息
      modelSaveService.saveFormMap(modelVo.getFormMap());
      repositoryService.saveModel(model);
      repositoryService.addModelEditorSource(model.getId(), modelVo.getJson_xml().getBytes("utf-8"));
      InputStream svgStream = new ByteArrayInputStream(modelVo.getSvg_xml().getBytes("utf-8"));
      TranscoderInput input = new TranscoderInput(svgStream);
      PNGTranscoder transcoder = new PNGTranscoder();
      // Setup output
      ByteArrayOutputStream outStream = new ByteArrayOutputStream();
      TranscoderOutput output = new TranscoderOutput(outStream);
      // Do the transformation
      transcoder.transcode(input, output);
      final byte[] result = outStream.toByteArray();
      repositoryService.addModelEditorSourceExtra(model.getId(), result);
      outStream.close();
    } catch (Exception e) {
      log.error("Error saving model", e);
      throw new ActivitiException("Error saving model", e);
    }
  }
  /**
   * 获取流程json文件
   * @return
   */
  @GetMapping(value="/editor/stencilset",produces = "application/json;charset=utf-8")
  @ResponseBody
  public String getStencilset() {
    try(InputStream stencilsetStream = this.getClass().getClassLoader().getResourceAsStream("stencilset.json")) {
      if(stencilsetStream!=null){
        return IOUtils.toString(stencilsetStream, "utf-8");
      }else{
        return "{}";
      }
    } catch (Exception e) {
      throw new ActivitiException("Error while loading stencil set", e);
    }
  }
  /**
   * 获取流程json信息
   * @param modelId
   * @return
   */
  @SuppressWarnings("deprecation")
  @ApiOperation(value = "通过modelId获取模版的json信息", notes = "通过modelId获取模版的json信息")
  @RequestMapping(value="/model/{modelId}/json", method = RequestMethod.GET, produces = "application/json")
  public ObjectNode getEditorJson(@PathVariable String modelId) {
    ObjectNode modelNode = null;
    Model model = repositoryService.getModel(modelId);
    if (model != null) {
      try {
        if (StringUtils.isNotEmpty(model.getMetaInfo())) {
          modelNode = (ObjectNode) objectMapper.readTree(model.getMetaInfo());
        } else {
          modelNode = objectMapper.createObjectNode();
          modelNode.put(MODEL_NAME, model.getName());
        }
        //TODO  这里做APP隔离
        modelNode.put("key",model.getKey());
        modelNode.put("category",model.getCategory());
        modelNode.put(MODEL_ID, model.getId());
        ObjectNode editorJsonNode = (ObjectNode) objectMapper.readTree(
                new String(repositoryService.getModelEditorSource(model.getId()), "utf-8"));
        modelNode.put("model", editorJsonNode);
      } catch (Exception e) {
        log.error("Error creating model JSON", e);
        throw new ActivitiException("Error creating model JSON", e);
      }
    }
    return modelNode;
  }

  @SuppressWarnings("deprecation")
  @ApiOperation(value = "通过deploymentId获取模版的json信息", notes = "通过deploymentId获取模版的json信息")
  @RequestMapping(value="/info/{deploymentId}/json", method = RequestMethod.GET, produces = "application/json")
  public ObjectNode getEditorJsonBydevId(@PathVariable String deploymentId) {
    String modelId = modelerService.modelId(deploymentId);
    if(StringUtils.isBlank(modelId)){
      return null;
    }
    ObjectNode modelNode = null;
    Model model = repositoryService.getModel(modelId);
    if (model != null) {
      try {
        if (StringUtils.isNotEmpty(model.getMetaInfo())) {
          modelNode = (ObjectNode) objectMapper.readTree(model.getMetaInfo());
        } else {
          modelNode = objectMapper.createObjectNode();
          modelNode.put(MODEL_NAME, model.getName());
        }
        //TODO  这里做APP隔离
        modelNode.put("key",model.getKey());
        modelNode.put("category",model.getCategory());
        modelNode.put(MODEL_ID, model.getId());
        ObjectNode editorJsonNode = (ObjectNode) objectMapper.readTree(
                new String(repositoryService.getModelEditorSource(model.getId()), "utf-8"));
        modelNode.put("model", editorJsonNode);
      } catch (Exception e) {
        log.error("Error creating model JSON", e);
        throw new ActivitiException("Error creating model JSON", e);
      }
    }
    return modelNode;
  }
}
