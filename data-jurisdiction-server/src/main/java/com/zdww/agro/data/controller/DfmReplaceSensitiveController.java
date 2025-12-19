package com.zdww.agro.data.controller;

import com.zdww.agro.data.entity.DataaccessInterface;
import com.zdww.agro.data.entity.DbSource;
import com.zdww.agro.data.entity.DfmCustomTransition;
import com.zdww.agro.data.entity.DfmReplaceSensitive;
import com.zdww.agro.data.service.IDfmCustomTransitionService;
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
 * 字段脱敏规则 提供者
 *
 * @author
 * @date 2021-07-24
 */
@RestController
@RequestMapping("/sensitive")
public class DfmReplaceSensitiveController
{
	protected final Logger logger = LoggerFactory.getLogger(this.getClass());
	@Autowired
	private IDfmReplaceSensitiveService dfmReplaceSensitiveService;


	@Autowired
	private IDfmCustomTransitionService dfmCustomTransitionService;

	/**
	 * 查询规则列表
	 */
	@GetMapping(value = "/List")
	@ResponseBody
	public List<DfmReplaceSensitive> List(DfmReplaceSensitive dfmReplaceSensitive){
		List<DfmReplaceSensitive> dfmReplaceSensitiveList= null;
		try {
			dfmReplaceSensitiveList = dfmReplaceSensitiveService.selectDfmReplaceSensitiveList(dfmReplaceSensitive);
		} catch (Exception e) {
			logger.info("查询规则列表失败"+ ExceptionUtil.getExceptionMessage(e));
		}
		return dfmReplaceSensitiveList;
	}


	/**
	 * 新增规则
	 */
	@PostMapping(value="/add")
	@ResponseBody
	public Map<String,Object> add(@RequestBody DfmReplaceSensitive dfmReplaceSensitive)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		try {
			int row =dfmReplaceSensitiveService.insertDfmReplaceSensitive(dfmReplaceSensitive);
			if(row>0){
				j.put("code",0);
				j.put("msg","新增成功");
			}else{
				j.put("code",1);
				j.put("msg","新增失败");
			}
		} catch (Exception e) {
			logger.info("新增规则失败"+ ExceptionUtil.getExceptionMessage(e));
		}
		return j;
	}

	/**
	 * 修改规则
	 */
	@PostMapping(value="/edit")
	@ResponseBody
	public Map<String,Object> edit(@RequestBody DfmReplaceSensitive dfmReplaceSensitive)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		try {
			int row =dfmReplaceSensitiveService.updateDfmReplaceSensitive(dfmReplaceSensitive);
			if(row>0){
				j.put("code",0);
				j.put("msg","修改成功");
			}else{
				j.put("code",1);
				j.put("msg","修改失败");
			}
		} catch (Exception e) {
			logger.info("修改规则失败"+ ExceptionUtil.getExceptionMessage(e));
		}
		return j;
	}

	/**
	 * 删除规则
	 */
	@GetMapping(value="/remove/{id}")
	@ResponseBody
	public Map<String,Object> remove(@PathVariable("id") Long id)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		try {
			int row=dfmReplaceSensitiveService.deleteDfmReplaceSensitiveById(id);
			if(row>0){
				j.put("code",0);
				j.put("msg","删除成功");
			}else{
				j.put("code",1);
				j.put("msg","删除失败");
			}
		} catch (Exception e) {
			logger.info("删除规则失败"+ ExceptionUtil.getExceptionMessage(e));
		}

		return j;
	}


	/**
	 * 查询${tableComment}
	 */
	@GetMapping(value="/get/{id}")
	public DfmReplaceSensitive get(@PathVariable("id") Long id)
	{
		return dfmReplaceSensitiveService.selectDfmReplaceSensitiveById(id);

	}


	/**
	 * 新增多数据源管理
	 */
	@GetMapping(value="/getCustomData/{id}")
	@ResponseBody
	public List<DfmCustomTransition> getCustomData(@PathVariable("id") Long id)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		DfmCustomTransition dfmCustomTransition=new DfmCustomTransition();
		dfmCustomTransition.setFid(id);
		List<DfmCustomTransition> dataaccessInterfaceList=dfmCustomTransitionService.selectDfmCustomTransitionList(dfmCustomTransition);
		return dataaccessInterfaceList;
	}



}
