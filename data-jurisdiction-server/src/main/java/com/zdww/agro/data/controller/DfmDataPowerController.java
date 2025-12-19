package com.zdww.agro.data.controller;

import com.zdww.agro.data.entity.DbSource;
import com.zdww.agro.data.entity.DfmDataPower;
import com.zdww.agro.data.entity.DfmDataStructure;
import com.zdww.agro.data.entity.DfmReplaceSensitive;
import com.zdww.agro.data.service.IDfmDataPowerService;
import com.zdww.agro.data.util.ExceptionUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 数据权限
 *
 * @author
 * @date 2021-07-24
 */
@RestController
@RequestMapping("/power")
public class DfmDataPowerController
{
	protected final Logger logger = LoggerFactory.getLogger(this.getClass());
	@Autowired
	private IDfmDataPowerService dfmDataPowerService;
	@Autowired
	private RedisTemplate redisTemplate;

	/**
	 * 查询${tableComment}
	 */
	@GetMapping(value="/get/{id}")
	public DfmDataPower get(@PathVariable("id") Long id)
	{
		return dfmDataPowerService.selectDfmDataPowerById(id);

	}

	/**
	 * 删除规则字段
	 * @param id
	 */
	@GetMapping(value="/deleteFeile/{id}")
	@ResponseBody
	public Map<String,Object> deleteFeile(@PathVariable("id") Long id)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		try {
			int row=dfmDataPowerService.deleteDfmDataPowerById(id);
			if(row>0){
				j.put("code",0);
				j.put("msg","删除成功");
			}else{
				j.put("code",1);
				j.put("msg","删除失败");
			}
		} catch (Exception e) {
			logger.info("删除规则字段失败"+ ExceptionUtil.getExceptionMessage(e));
		}
		return j;
	}

	/**
	 * 保存规则字段
	 * @param data
	 */
	@PostMapping(value="/savePower")
	@ResponseBody
	public Map<String,Object> savePower(@RequestBody List<Map<String,Object>> data)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		try {
			Long interfaceId=Long.valueOf(data.get(0).get("interfaceId").toString());
			if(data.size()>0){
				for (int i=0;i<data.size();i++){
					DfmDataPower dfmDataPower=new DfmDataPower();

					if(data.get(i).get("ruleField")!=null&&data.get(i).get("ruleField")!=""){
						dfmDataPower.setRuleField(data.get(i).get("ruleField").toString());
					}
					if(data.get(i).get("ruleCondition")!=null&&data.get(i).get("ruleCondition")!=""){
						dfmDataPower.setRuleCondition(data.get(i).get("ruleCondition").toString());
					}
					if(data.get(i).get("ruleValue")!=null&&data.get(i).get("ruleValue")!=""){
						dfmDataPower.setRuleValue(data.get(i).get("ruleValue").toString());
					}
					if(data.get(i).get("conditionDescribe")!=null&&data.get(i).get("conditionDescribe")!=""){
						dfmDataPower.setConditionDescribe(data.get(i).get("conditionDescribe").toString());
					}
					if(data.get(i).get("state")!=null&&data.get(i).get("state")!=""){
						dfmDataPower.setState(data.get(i).get("state").toString());
					}
					if(data.get(i).get("environmentIdentify")!=null&&data.get(i).get("environmentIdentify")!=""){
						dfmDataPower.setEnvironmentIdentify(data.get(i).get("environmentIdentify").toString());
					}
					if(data.get(i).get("interfaceId")!=null&&data.get(i).get("interfaceId")!=""){
						dfmDataPower.setInterfaceId(Long.valueOf(data.get(i).get("interfaceId").toString()));
					}else{
						dfmDataPower.setInterfaceId(interfaceId);
					}
					if(data.get(i).get("id")!=null&&data.get(i).get("id")!=""){
						dfmDataPower.setId(Long.valueOf(data.get(i).get("id").toString()));
						dfmDataPowerService.updateDfmDataPower(dfmDataPower);
					}else{
						dfmDataPowerService.insertDfmDataPower(dfmDataPower);
					}
					redisTemplate.delete( "powerList_"+dfmDataPower.getEnvironmentIdentify()+"_"+dfmDataPower.getInterfaceId());
				}
			}
			j.put("code",0);
		} catch (NumberFormatException e) {
			logger.info("保存规则字段失败"+ ExceptionUtil.getExceptionMessage(e));
		}
		return j;
	}
}
