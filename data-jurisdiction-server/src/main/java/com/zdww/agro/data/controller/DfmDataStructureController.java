package com.zdww.agro.data.controller;

import com.zdww.agro.data.entity.*;
import com.zdww.agro.data.service.IDfmDataPowerService;
import com.zdww.agro.data.service.IDfmDataStructureService;
import com.zdww.agro.data.service.IDfmReplaceSensitiveService;
import com.zdww.agro.data.util.ExceptionUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 数据访问>数据结构配置 提供者
 *
 * @author
 * @date 2021-07-24
 */
@RestController
@RequestMapping("/structure")
public class DfmDataStructureController
{
	protected final Logger logger = LoggerFactory.getLogger(this.getClass());
	@Autowired
	private IDfmDataStructureService dfmDataStructureService;
	@Autowired
	private IDfmDataPowerService dfmDataPowerService;

	@Autowired
	private IDfmReplaceSensitiveService dfmReplaceSensitiveService;
	/**
	 * 查询${tableComment}
	 */
	@GetMapping(value="/get/{id}")
	public DfmDataStructure get(@PathVariable("id") Long id)
	{
		return dfmDataStructureService.selectDfmDataStructureById(id);

	}



	/**
	 * 查询数据接口数据
	 * @param interfaceId
	 */
	@GetMapping(value="/getDataStructureList/{interfaceId}")
	@ResponseBody
	public Map<String,Object> getDataStructureList(@PathVariable("interfaceId") Long interfaceId)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		Map<String,Object> data= null;
		try {
			DfmDataStructure dfmDataStructure = new DfmDataStructure();
			dfmDataStructure.setInterfaceId(interfaceId);
			DfmDataPower dfmDataPower=new DfmDataPower();
			dfmDataPower.setInterfaceId(interfaceId);
			List<DfmDataStructure> dfmDataStructureList=dfmDataStructureService.selectDfmDataStructureList(dfmDataStructure);
			List<DfmDataPower> dfmDataPowerList=dfmDataPowerService.selectPowerList(dfmDataPower);
			List<DfmReplaceSensitive> dfmReplaceSensitiveLlist=dfmReplaceSensitiveService.selectDfmReplaceSensitiveList(new DfmReplaceSensitive());
			data = new HashMap<String,Object>();
			data.put("dfmDataStructureList",dfmDataStructureList);
			data.put("dfmDataPowerList",dfmDataPowerList);
			data.put("dfmReplaceSensitiveLlist",dfmReplaceSensitiveLlist);
		} catch (Exception e) {
			logger.info("查询数据接口数据失败"+ ExceptionUtil.getExceptionMessage(e));
		}
		return data;
	}

	/**
	 * 修改数据授权和条件
	 *
	 */
	@PostMapping(value="/editStructureAndPower")
	@ResponseBody
	public Map<String,Object> editStructureAndPower(@RequestBody Map<String,Object> data)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		try {
			List<Map<String,Object>> dfmDataStructureList= (List<Map<String, Object>>) data.get("dfmDataStructureDta");
			Long interfaceId =Long.valueOf(dfmDataStructureList.get(0).get("interfaceId").toString());
			if(dfmDataStructureList.size()>0){
				for (int i=0;i<dfmDataStructureList.size();i++){
					DfmDataStructure dfmDataStructure=new DfmDataStructure();
					dfmDataStructure.setId(Long.valueOf(dfmDataStructureList.get(i).get("id").toString()));
					if(dfmDataStructureList.get(i).get("field")!=null&&dfmDataStructureList.get(i).get("field")!=""){
						dfmDataStructure.setField(dfmDataStructureList.get(i).get("field").toString());
					}
					if(dfmDataStructureList.get(i).get("fieldRemarks")!=null&&dfmDataStructureList.get(i).get("fieldRemarks")!=""){
						dfmDataStructure.setFieldRemarks(dfmDataStructureList.get(i).get("fieldRemarks").toString());
					}
					if(dfmDataStructureList.get(i).get("isVisible")!=null&&dfmDataStructureList.get(i).get("isVisible")!=""){
						dfmDataStructure.setIsVisible(dfmDataStructureList.get(i).get("isVisible").toString());
					}
					if(dfmDataStructureList.get(i).get("dataFormat")!=null&&dfmDataStructureList.get(i).get("dataFormat")!=""){
						dfmDataStructure.setDataFormat(dfmDataStructureList.get(i).get("dataFormat").toString());
					}
					if(dfmDataStructureList.get(i).get("isReplaceSensitive")!=null&&dfmDataStructureList.get(i).get("isReplaceSensitive")!=""){
						dfmDataStructure.setIsReplaceSensitive(dfmDataStructureList.get(i).get("isReplaceSensitive").toString());
					}
					if(dfmDataStructureList.get(i).get("replaceSensitiveId")!=null&&dfmDataStructureList.get(i).get("replaceSensitiveId")!=""){
						dfmDataStructure.setReplaceSensitiveId(Long.valueOf(dfmDataStructureList.get(i).get("replaceSensitiveId").toString()));
						DfmReplaceSensitive dfmReplaceSensitive=dfmReplaceSensitiveService.selectDfmReplaceSensitiveById(Long.valueOf(dfmDataStructureList.get(i).get("replaceSensitiveId").toString()));
						dfmDataStructure.setReplaceSensitiveRules(dfmReplaceSensitive.getDescribename());
					}

					if(dfmDataStructureList.get(i).get("customTransitionId")!=null&&dfmDataStructureList.get(i).get("customTransitionId")!=""){
						dfmDataStructure.setCustomTransitionId(Long.valueOf(dfmDataStructureList.get(i).get("customTransitionId").toString()));
					}
					if(dfmDataStructureList.get(i).get("customTransitionDescribe")!=null&&dfmDataStructureList.get(i).get("customTransitionDescribe")!=""){
						dfmDataStructure.setCustomTransitionDescribe(dfmDataStructureList.get(i).get("customTransitionDescribe").toString());
					}
					if(dfmDataStructureList.get(i).get("interfaceId")!=null&&dfmDataStructureList.get(i).get("interfaceId")!=""){
						dfmDataStructure.setInterfaceId(new Long(Long.valueOf(dfmDataStructureList.get(i).get("interfaceId").toString())));
					}
					dfmDataStructureService.updateDfmDataStructure(dfmDataStructure);
				}
			}
			List<Map<String,Object>> dfmDataPowerList= (List<Map<String, Object>>) data.get("dataSource");
			if(dfmDataPowerList.size()>0){
				for (int i=0;i<dfmDataPowerList.size();i++){
					DfmDataPower dfmDataPower=new DfmDataPower();

					if(dfmDataPowerList.get(i).get("ruleField")!=null&&dfmDataPowerList.get(i).get("ruleField")!=""){
						dfmDataPower.setRuleField(dfmDataPowerList.get(i).get("ruleField").toString());
					}
					if(dfmDataPowerList.get(i).get("ruleCondition")!=null&&dfmDataPowerList.get(i).get("ruleCondition")!=""){
						dfmDataPower.setRuleCondition(dfmDataPowerList.get(i).get("ruleCondition").toString());
					}
					if(dfmDataPowerList.get(i).get("ruleValue")!=null&&dfmDataPowerList.get(i).get("ruleValue")!=""){
						dfmDataPower.setRuleValue(dfmDataPowerList.get(i).get("ruleValue").toString());
					}
					if(dfmDataPowerList.get(i).get("conditionDescribe")!=null&&dfmDataPowerList.get(i).get("conditionDescribe")!=""){
						dfmDataPower.setConditionDescribe(dfmDataPowerList.get(i).get("conditionDescribe").toString());
					}
					if(dfmDataPowerList.get(i).get("state")!=null&&dfmDataPowerList.get(i).get("state")!=""){
						dfmDataPower.setState(dfmDataPowerList.get(i).get("state").toString());
					}
					if(dfmDataPowerList.get(i).get("environmentIdentify")!=null&&dfmDataPowerList.get(i).get("environmentIdentify")!=""){
						dfmDataPower.setEnvironmentIdentify(dfmDataPowerList.get(i).get("environmentIdentify").toString());
					}
					if(dfmDataPowerList.get(i).get("interfaceId")!=null&&dfmDataPowerList.get(i).get("interfaceId")!=""){
						dfmDataPower.setInterfaceId(Long.valueOf(dfmDataPowerList.get(i).get("interfaceId").toString()));
					}else{
						dfmDataPower.setInterfaceId(interfaceId);
					}
					if(dfmDataPowerList.get(i).get("id")!=null&&dfmDataPowerList.get(i).get("id")!=""){
						dfmDataPower.setId(Long.valueOf(dfmDataPowerList.get(i).get("id").toString()));
						dfmDataPowerService.updateDfmDataPower(dfmDataPower);
					}else{
						dfmDataPowerService.insertDfmDataPower(dfmDataPower);
					}
				}
			}
			j.put("code",0);
			j.put("msg","提交成功");
		} catch (NumberFormatException e) {
			logger.info("修改数据授权和条件失败"+ ExceptionUtil.getExceptionMessage(e));
		}

		return j;
	}

}
