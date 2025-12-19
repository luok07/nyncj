package com.zdww.agro.manager.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.zdww.agro.manager.api.serverce.UserApi;
import com.zdww.agro.manager.dto.DeploymentInfo;
import com.zdww.agro.manager.dto.JsonResponse;
import com.zdww.agro.manager.dto.ModelDTO;
import com.zdww.agro.manager.dto.ProcessDefinitionDTO;
import com.zdww.agro.manager.service.ModelSaveService;
import com.zdww.agro.manager.service.ModelerService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.activiti.bpmn.converter.BpmnXMLConverter;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.editor.language.json.converter.BpmnJsonConverter;
import org.activiti.engine.ProcessEngineConfiguration;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.repository.*;
import org.activiti.engine.runtime.ProcessInstance;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * 流程控制器
 * liuzhize 2019年3月7日下午3:28:14
 */
@Controller
@Slf4j
@Api(value = "模版控制", tags = {"模版控制"})
@RequestMapping("/modeler")
public class ModelerController {

    @Autowired
    private RepositoryService repositoryService;
	@Autowired
	private ModelerService modelerService;
	@Resource
	private RuntimeService runtimeService;
	@Resource
	private ProcessEngineConfiguration processEngineConfiguration;
	@Resource
	private ModelSaveService modelSaveService;
	@Resource
	private UserApi userApi;

	@ResponseBody
	@GetMapping("/modelId/{deploymentId}")
	@ApiOperation(value = "通过deploymentId获取模版ID", notes = "删除模板")
	public JsonResponse<String> modelId(@PathVariable("deploymentId") String deploymentId){
		return JsonResponse.ok(modelerService.modelId(deploymentId));
	}

	@ResponseBody
	@DeleteMapping("/modeler/{modelId}")
	@ApiOperation(value = "删除模板", notes = "删除模板")
	public JsonResponse<Map<String, String>> deleteModeler(@PathVariable("modelId") String modelId){
		Map<String, String> map = modelerService.deleteModeler(modelId);
		return JsonResponse.ok(map);
	}

	@ApiOperation(value = "获取所有模版列表", notes = "获取模版列表")
	@ResponseBody
	@GetMapping("/modeler/{pageNo}/{pageSize}")
	public JsonResponse<ArrayList<ModelDTO>> getModeler(@PathVariable ("pageNo") Integer pageNo,
                                                     @PathVariable ("pageSize") Integer pageSize,
													 String appId,
													 String category,
													 String userId,
													 boolean admin) {
		ModelQuery modelQuery = repositoryService.createModelQuery();
		if(StringUtils.isNotBlank(appId)){
			modelQuery.modelKey(appId);
			if(null!=category){
				modelQuery.modelCategoryLike("%"+category+"%");
			}
			long count = modelQuery.count();
			List<Model> list = modelQuery.orderByCreateTime()
					.desc()
					.listPage((pageNo - 1) * pageSize, pageSize);
			ArrayList<ModelDTO> result = new ArrayList<>();
			for(Model m : list){
				ModelDTO modelDTO = new ModelDTO();
				BeanUtils.copyProperties(m,modelDTO);
				result.add(modelDTO);
			}
			return JsonResponse.ok(result,count);
		}else{
			if(null!=category){
				modelQuery.modelCategoryLike("%"+category+"%");
			}
			if(admin){
				long count = modelQuery.count();
				List<Model> list = modelQuery.orderByCreateTime()
						.desc()
						.listPage((pageNo-1)*pageSize,pageSize);
				ArrayList<ModelDTO> result = new ArrayList<>();
				for(Model m : list){
					ModelDTO modelDTO = new ModelDTO();
					BeanUtils.copyProperties(m,modelDTO);
					result.add(modelDTO);
				}
				return JsonResponse.ok(result,count);
			}
			List<Model> list = modelQuery.orderByCreateTime()
					.desc()
					.list();
			Long count = 0L;
			List<Map<String, Object>> authorizeAppList = userApi.getAuthorizeAppList(userId);
			HashSet<String> appCodes = new HashSet<>();
			for(Map<String, Object> map:authorizeAppList){
				if(map==null){
					continue;
				}
				if(map.get("appCode")!=null&&!"".equals(map.get("appCode"))){
					appCodes.add((String) map.get("appCode"));
				}
			}

			ArrayList<ModelDTO> result = new ArrayList<>();
			for(Model m : list){
				ModelDTO modelDTO = new ModelDTO();
				BeanUtils.copyProperties(m,modelDTO);
				if(appCodes.contains(modelDTO.getKey())){
					count++;
					result.add(modelDTO);
				}
			}
			ArrayList<ModelDTO> last = new ArrayList<>();
			for(int i = 0;i<result.size();i++){
				if(i>=((pageNo - 1) * pageSize+pageSize)){
					break;
				}
				if(i<(pageNo - 1) * pageSize){
					continue;
				}
				last.add(result.get(i));
			}
			return JsonResponse.ok(last,count);
		}

	}

	@ApiOperation(value = "通过模版名称获取模版列表", notes = "通过模版名称获取模版列表")
	@ResponseBody
	@GetMapping("/modelerByName/{pageNo}/{pageSize}")
	public JsonResponse<ArrayList<ModelDTO>> getModelerByName(@PathVariable ("pageNo") Integer pageNo,
													 @PathVariable ("pageSize") Integer pageSize,
													 String name,
													 String appId,String userId,boolean admin) {
		ModelQuery modelQuery = repositoryService.createModelQuery();
		if(StringUtils.isNotBlank(name)){
			modelQuery.modelNameLike("%"+name+"%");
		}
		if(StringUtils.isNotBlank(appId)){
			modelQuery.modelKey(appId);
			long count = modelQuery.count();
			List<Model> list = modelQuery
					.orderByCreateTime()
					.desc()
					.listPage((pageNo-1)*pageSize,pageSize);
			ArrayList<ModelDTO> result = new ArrayList<>();
			for(Model m : list){
				ModelDTO modelDTO = new ModelDTO();
				BeanUtils.copyProperties(m,modelDTO);
				result.add(modelDTO);
			}
			return JsonResponse.ok(result,count);
		}else{
			if(admin){
				long count = modelQuery.count();
				List<Model> list = modelQuery
						.orderByCreateTime()
						.desc()
						.listPage((pageNo-1)*pageSize,pageSize);
				ArrayList<ModelDTO> result = new ArrayList<>();
				for(Model m : list){
					ModelDTO modelDTO = new ModelDTO();
					BeanUtils.copyProperties(m,modelDTO);
					result.add(modelDTO);
				}
				return JsonResponse.ok(result,count);
			}
			List<Model> list = modelQuery
					.orderByCreateTime()
					.desc()
					.list();
			Long count = 0L;
			List<Map<String, Object>> authorizeAppList = userApi.getAuthorizeAppList(userId);
			HashSet<String> appCodes = new HashSet<>();
			for(Map<String, Object> map:authorizeAppList){
				if(map==null){
					continue;
				}
				if(map.get("appCode")!=null&&!"".equals(map.get("appCode"))){
					appCodes.add((String) map.get("appCode"));
				}
			}
			ArrayList<ModelDTO> result = new ArrayList<>();
			for(Model m : list){
				ModelDTO modelDTO = new ModelDTO();
				BeanUtils.copyProperties(m,modelDTO);
				if(appCodes.contains(modelDTO.getKey())){
					count++;
					result.add(modelDTO);
				}
			}
			ArrayList<ModelDTO> last = new ArrayList<>();
			for(int i = 0;i<result.size();i++){
				if(i>=((pageNo - 1) * pageSize+pageSize)){
					break;
				}
				if(i<(pageNo - 1) * pageSize){
					continue;
				}
				last.add(result.get(i));
			}
			return JsonResponse.ok(last,count);
		}

	}
//	部署>>>>>>>>>>>>>>>>

	@ApiOperation(value = "通过modelId发布模板实例", notes = "通过modelId发起模板实例")
	@ResponseBody
	@PostMapping("/deployment/{modelId}/{appId}")
	public JsonResponse<Map<String, String>> doDeployment(@PathVariable("modelId") String modelId,
														  @PathVariable("appId") String appId){
		Map<String, String> map = new HashMap<>();
		try {
			Model modelData = repositoryService.getModel(modelId);
			byte[] bytes = repositoryService.getModelEditorSource(modelData.getId());
			if (bytes == null) {
				map.put("code", "FAILURE");
				return JsonResponse.ok(map);
			}
			JsonNode modelNode = new ObjectMapper().readTree(bytes);
			BpmnModel model = new BpmnJsonConverter().convertToBpmnModel(modelNode);
			Deployment deployment = repositoryService.createDeployment()
					.name(modelData.getName())
					.key(appId)
					.addBpmnModel(modelData.getKey()+".bpmn20.xml", model)
					.deploy();
			modelData.setDeploymentId(deployment.getId());
			repositoryService.saveModel(modelData);
			modelSaveService.saveDeploymentMap(modelId,deployment.getId());
			map.put("code", "SUCCESS");
		} catch (Exception e) {
			log.error("部署modelId:{}模型服务异常：{}",modelId,e);
			map.put("code", "FAILURE");
			JsonResponse.badRequest("模版信息不全");
		}
		return JsonResponse.ok(map);
	}

	@ApiOperation(value = "通过deploymentId删除部署模版实例", notes = "通过deploymentId删除部署模版实例")
	@ResponseBody
	@DeleteMapping("/deployment/{deploymentId}")
	public JsonResponse<Object> delDeployment(@PathVariable("deploymentId") String deploymentId){
		try {
			repositoryService.deleteDeployment(deploymentId);
		} catch (Exception e) {
			log.error("已存在相关实例：{}",e);
			return JsonResponse.badRequest("请先删除相关实例");
		}
		return JsonResponse.ok();
	}

	@ApiOperation(value = "获取已发起模版实例列表", notes = "获取已发起模版实例列表")
	@ResponseBody
	@GetMapping("/deployment/{pageNo}/{pageSize}")
	public JsonResponse<ArrayList<DeploymentInfo>> getDeployment(@PathVariable ("pageNo") Integer pageNo,
														@PathVariable ("pageSize") Integer pageSize,
														String appId,String userId,boolean admin){
		DeploymentQuery deploymentQuery = repositoryService.createDeploymentQuery();
		if(StringUtils.isNotBlank(appId)){
			deploymentQuery.deploymentKey(appId);
			long count = deploymentQuery.count();
			List<Deployment> list = deploymentQuery
					.orderByDeploymenTime()
					.desc()
					.listPage((pageNo-1)*pageSize,pageSize);
			ArrayList<DeploymentInfo> result = new ArrayList<>();
			for(Deployment d:list){
				DeploymentInfo deploymentInfo = new DeploymentInfo();
				BeanUtils.copyProperties(d,deploymentInfo);
				result.add(deploymentInfo);
			}
			return JsonResponse.ok(result,count);
		}else{
			if(admin){
				long count = deploymentQuery.count();
				List<Deployment> list = deploymentQuery
						.orderByDeploymenTime()
						.desc()
						.listPage((pageNo-1)*pageSize,pageSize);
				ArrayList<DeploymentInfo> result = new ArrayList<>();
				for(Deployment d:list){
					DeploymentInfo deploymentInfo = new DeploymentInfo();
					BeanUtils.copyProperties(d,deploymentInfo);
					result.add(deploymentInfo);
				}
				return JsonResponse.ok(result,count);
			}
			List<Deployment> list = deploymentQuery
					.orderByDeploymenTime()
					.desc()
					.list();
			Long count = 0L;
			List<Map<String, Object>> authorizeAppList = userApi.getAuthorizeAppList(userId);
			HashSet<String> appCodes = new HashSet<>();
			for(Map<String, Object> map:authorizeAppList){
				if(map==null){
					continue;
				}
				if(map.get("appCode")!=null&&!"".equals(map.get("appCode"))){
					appCodes.add((String) map.get("appCode"));
				}
			}
			ArrayList<DeploymentInfo> result = new ArrayList<>();
			for(Deployment m : list){
				DeploymentInfo deploymentInfo = new DeploymentInfo();
				BeanUtils.copyProperties(m,deploymentInfo);
				if(appCodes.contains(deploymentInfo.getKey())) {
					count++;
					result.add(deploymentInfo);
				}
			}
			ArrayList<DeploymentInfo> last = new ArrayList<>();
			for(int i = 0;i<result.size();i++){
				if(i>=((pageNo - 1) * pageSize+pageSize)){
					break;
				}
				if(i<(pageNo - 1) * pageSize){
					continue;
				}
				last.add(result.get(i));
			}
			return JsonResponse.ok(last,count);
		}

	}
//TODO
	@ApiOperation(value = "模版名称查询已发起模版实例列表", notes = "模版名称查询已发起模版实例列表")
	@ResponseBody
	@GetMapping("/deploymentByName/{pageNo}/{pageSize}")
	public JsonResponse<ArrayList<DeploymentInfo>> getDeployment(@PathVariable ("pageNo") Integer pageNo,
														@PathVariable ("pageSize") Integer pageSize,
														String name,
														String appId,String userId,boolean admin){
		DeploymentQuery deploymentQuery = repositoryService.createDeploymentQuery();
		if(StringUtils.isNotBlank(name)){
			deploymentQuery.deploymentNameLike("%"+name+"%");
		}
		if(StringUtils.isNotBlank(appId)){
			deploymentQuery.deploymentKey(appId);
			long count = deploymentQuery.count();
			List<Deployment> list =deploymentQuery
					.orderByDeploymenTime()
					.desc()
					.listPage((pageNo-1)*pageSize,pageSize);

			ArrayList<DeploymentInfo> result = new ArrayList<>();
			for(Deployment d:list){
				DeploymentInfo deploymentInfo = new DeploymentInfo();
				BeanUtils.copyProperties(d,deploymentInfo);
				result.add(deploymentInfo);
			}
			return JsonResponse.ok(result,count);
		}else{
			if(admin){
				long count = deploymentQuery.count();
				List<Deployment> list =deploymentQuery
						.orderByDeploymenTime()
						.desc()
						.listPage((pageNo-1)*pageSize,pageSize);
				ArrayList<DeploymentInfo> result = new ArrayList<>();
				for(Deployment d:list){
					DeploymentInfo deploymentInfo = new DeploymentInfo();
					BeanUtils.copyProperties(d,deploymentInfo);
					result.add(deploymentInfo);
				}
				return JsonResponse.ok(result,count);
			}
			List<Deployment> list = deploymentQuery
					.orderByDeploymenTime()
					.desc()
					.list();
			Long count = 0L;
			List<Map<String, Object>> authorizeAppList = userApi.getAuthorizeAppList(userId);
			HashSet<String> appCodes = new HashSet<>();
			for(Map<String, Object> map:authorizeAppList){
				if(map==null){
					continue;
				}
				if(map.get("appCode")!=null&&!"".equals(map.get("appCode"))){
					appCodes.add((String) map.get("appCode"));
				}
			}
			ArrayList<DeploymentInfo> result = new ArrayList<>();
			for(Deployment m : list){
				DeploymentInfo deploymentInfo = new DeploymentInfo();
				BeanUtils.copyProperties(m,deploymentInfo);
				if(appCodes.contains(deploymentInfo.getKey())) {
					count++;
					result.add(deploymentInfo);
				}
			}
			ArrayList<DeploymentInfo> last = new ArrayList<>();
			for(int i = 0;i<result.size();i++){
				if(i>=((pageNo - 1) * pageSize+pageSize)){
					break;
				}
				if(i<(pageNo - 1) * pageSize){
					continue;
				}
				last.add(result.get(i));
			}
			return JsonResponse.ok(last,count);
		}

	}
	@ApiOperation(value = "根据deploymentId查找部署信息", notes = "根据deploymentId查找部署信息")
	@ResponseBody
	@GetMapping ("/deployment/{deploymentId}")
	public JsonResponse<ArrayList<DeploymentInfo>> getDeployment(@PathVariable("deploymentId")String deploymentId){
		List<Deployment> deployments = repositoryService.createDeploymentQuery()
				.deploymentId(deploymentId)
				.list();
		ArrayList<DeploymentInfo> result = new ArrayList<>();
		for(Deployment d:deployments){
			DeploymentInfo deploymentInfo = new DeploymentInfo();
			BeanUtils.copyProperties(d,deploymentInfo);
			result.add(deploymentInfo);
		}
		return JsonResponse.ok(result);
	}
	/**
	 * 撤销流程定义
	 * @param modelId 模型ID
	 * @return obj
	 */
	@ResponseBody
	@DeleteMapping("/revokeDeployment/{modelId}")
	public Object revokeDeployment(@PathVariable("modelId") String modelId){
		Map<String, String> map = new HashMap<String, String>();
		Model modelData = repositoryService.getModel(modelId);
		if(null != modelData){
			try {
				/**
				 * 参数不加true:为普通删除，如果当前规则下有正在执行的流程，则抛异常
				 * 参数加true:为级联删除,会删除和当前规则相关的所有信息，包括历史
				 */
				repositoryService.deleteDeployment(modelData.getDeploymentId(),true);
				map.put("code", "SUCCESS");
			} catch (Exception e) {
				log.error("撤销已部署流程服务异常：{}",e);
				map.put("code", "FAILURE");
			}
		}
		return map;
	}
	//	部署<<<<<<<<<<<<<<<<
	@ApiOperation(value = "获取发布实例详细信息,含实例ID", notes = "获取发布实例详细信息,含实例ID")
	@GetMapping("/instanse/{pageNo}/{pageSize}/{appId}")
	@ResponseBody
	public JsonResponse<ArrayList<ProcessDefinitionDTO>> instanse(@PathVariable ("pageNo") Integer pageNo,
										 @PathVariable ("pageSize") Integer pageSize,
										 String appId){
		ProcessDefinitionQuery processDefinitionQuery = repositoryService.createProcessDefinitionQuery();
		if(StringUtils.isNotBlank(appId)){
			processDefinitionQuery.processDefinitionKey(appId);
		}
		long count = processDefinitionQuery.count();
		List<ProcessDefinition> list = processDefinitionQuery
							.listPage((pageNo-1)*pageSize,pageSize);

		ArrayList<ProcessDefinitionDTO> result = new ArrayList<>();
		for(ProcessDefinition p :list){
			ProcessDefinitionDTO processDefinitionDTO = new ProcessDefinitionDTO();
			BeanUtils.copyProperties(p,processDefinitionDTO);
			result.add(processDefinitionDTO);
		}
		return JsonResponse.ok(result,count);
	}

//	@ApiOperation(value = "根据key删除部署", notes = "根据key删除部署")
//	@DeleteMapping ("/deployment/{key}")
//	public JsonResponse<Object> delDeployment(@PathVariable("key")String key){
//		List<ProcessDefinition> list = repositoryService.createProcessDefinitionQuery().processDefinitionKey(key).list();
//		for (ProcessDefinition processDefinition : list) {
//			repositoryService.deleteDeployment(processDefinition.getDeploymentId(), true);
//		}
//		return JsonResponse.ok();
//	}


	@ApiOperation(value = "通过modelId部署流程", notes = "通过modelId部署流程")
	@PostMapping("/deployById/{modelId}")
	public JsonResponse<Object> deployById(@PathVariable("modelId") String modelId){
		Deployment deployment;
		try {
			Model modelData = repositoryService.getModel(modelId);
			ObjectNode modelNode = (ObjectNode) new ObjectMapper().readTree(repositoryService.getModelEditorSource(modelData.getId()));
			byte[] bpmnBytes;

			BpmnModel model = new BpmnJsonConverter().convertToBpmnModel(modelNode);
			bpmnBytes = new BpmnXMLConverter().convertToXML(model);

			String processName = modelData.getName() + ".bpmn20.xml";
			deployment = repositoryService.createDeployment().name(modelData.getName()).addString(processName, new String(bpmnBytes, StandardCharsets.UTF_8)).deploy();
		} catch (IOException e) {
			log.error("通过ID发布流程失败:"+e.getMessage());
			return JsonResponse.error("发布失败");
		}
		return JsonResponse.ok(deployment);
	}

	@ApiOperation(value = "根据deploymentId查找定义信息", notes = "根据deploymentId查找定义信息")
	@GetMapping ("/definition/{deploymentId}")
	public JsonResponse<ArrayList<ProcessDefinitionDTO>> getDefinition(@PathVariable("deploymentId")String deploymentId){
		List<ProcessDefinition> list = repositoryService.createProcessDefinitionQuery()
				.deploymentId(deploymentId)
				.latestVersion()
				.list();
		ArrayList<ProcessDefinitionDTO> result = new ArrayList<>();
		for(ProcessDefinition p:list){
			ProcessDefinitionDTO processDefinitionDTO = new ProcessDefinitionDTO();
			BeanUtils.copyProperties(p,processDefinitionDTO);
			result.add(processDefinitionDTO);
		}
		return JsonResponse.ok(result);
	}

	@ApiOperation(value = "根据deploymentId获取图片", notes = "根据deploymentId获取图片")
	@GetMapping ("/deploymentPic/{deploymentId}")
	public void deploymentPic(@PathVariable("deploymentId")String deploymentId,HttpServletResponse response) throws IOException {
		ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery()
				.deploymentId(deploymentId)
				.singleResult();
		if(processDefinition==null){return;}
		String sourceName = processDefinition.getDiagramResourceName();
		response.setContentType("application/force-download");
		response.addHeader("Content-Disposition", "attachment;fileName=1.png");
		byte[] buffer = new byte[1024];
		if(sourceName==null){return ;}
		try (InputStream inputStream = repositoryService.getResourceAsStream(deploymentId, sourceName);
			 BufferedInputStream bis = new BufferedInputStream(inputStream);
			 OutputStream os = response.getOutputStream()) {
			int i = bis.read(buffer);
			while (i != -1) {
				os.write(buffer, 0, i);
				i = bis.read(buffer);
			}
		}catch (IOException e){
			log.error(e.getMessage());
		}
	}

	@ApiOperation(value = "获取当前执行节点的流程图", notes = "获取当前执行节点的流程图")
	@GetMapping ("/diagram/{processInstanceId}")
	public void getDiagram(@PathVariable("processInstanceId") String processInstanceId,
						   HttpServletResponse response) throws IOException {
		//获得流程实例
		ProcessInstance processInstance = runtimeService.createProcessInstanceQuery()
				.processInstanceId(processInstanceId).singleResult();
		if(processInstance==null){
			return ;
		}
		String processDefinitionId = StringUtils.EMPTY;
		processDefinitionId = processInstance.getProcessDefinitionId();
		//获取BPMN模型对象
		BpmnModel model = repositoryService.getBpmnModel(processDefinitionId);
		//获取流程实例当前的节点，需要高亮显示
		List<String> currentActs = Collections.EMPTY_LIST;
		currentActs = runtimeService.getActiveActivityIds(processInstance.getId());
		response.setContentType("application/force-download");
		response.addHeader("Content-Disposition", "attachment;fileName=1.png");
		byte[] buffer = new byte[1024];
		try (OutputStream os = response.getOutputStream();
			 InputStream inputStream = processEngineConfiguration
					 .getProcessDiagramGenerator()
					 .generateDiagram(model, "png", currentActs, new ArrayList<>(),
							 "宋体", "微软雅黑", "黑体", null, 2.0);
			 BufferedInputStream bis = new BufferedInputStream(inputStream)) {
			int i = bis.read(buffer);
			while (i != -1) {
				os.write(buffer, 0, i);
				i = bis.read(buffer);
			}
		}catch (IOException e){
			log.error(e.getMessage());
		}
	}
}
