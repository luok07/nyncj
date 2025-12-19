package com.zdww.agro.data.controller;

import com.zdww.agro.data.entity.DataaccessInterface;
import com.zdww.agro.data.entity.DfmCustomTransition;
import com.zdww.agro.data.service.IDfmCustomTransitionService;
import com.zdww.agro.data.util.ExceptionUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 自定义规则 提供者
 *
 * @author
 * @date 2021-07-24
 */
@RestController
@RequestMapping("/transition")
public class DfmCustomTransitionController
{
	protected final Logger logger = LoggerFactory.getLogger(this.getClass());
	@Autowired
	private IDfmCustomTransitionService dfmCustomTransitionService;

	/**
	 * 查询${tableComment}
	 */
	@GetMapping(value="/get/{id}")
	public DfmCustomTransition get(@PathVariable("id") Long id)
	{
		return dfmCustomTransitionService.selectDfmCustomTransitionById(id);

	}

	/**
	 * 查询自定义规则列表
	 */
	@GetMapping(value="/list")
	public List<DfmCustomTransition> list(DfmCustomTransition dfmCustomTransition)
	{
        return dfmCustomTransitionService.selectDfmCustomTransitionList(dfmCustomTransition);
	}


	/**
	 * 修改自定义规则列表
	 */
	@PostMapping(value = "/edit")
	@ResponseBody
	public Map<String,Object> edit(@RequestBody DfmCustomTransition dfmCustomTransition)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		try {
			int row=dfmCustomTransitionService.updateDfmCustomTransition(dfmCustomTransition);
			if(row>0){
				j.put("code",0);
				j.put("msg","修改成功");
			}else{
				j.put("code",1);
				j.put("msg","修改失败");
			}
		} catch (Exception e) {
			logger.info("修改自定义规则失败"+ ExceptionUtil.getExceptionMessage(e));
		}

		return j;
	}


	/**
	 * 添加自定义规则
	 */
	@PostMapping(value = "/add")
	@ResponseBody
	public Map<String,Object> add(@RequestBody DfmCustomTransition dfmCustomTransition)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		try {
			int row=dfmCustomTransitionService.insertDfmCustomTransition(dfmCustomTransition);
			if(row>0){
				j.put("code",0);
				j.put("msg","添加成功");
			}else{
				j.put("code",1);
				j.put("msg","添加失败");
			}
		} catch (Exception e) {
			logger.info("添加自定义规则失败"+ ExceptionUtil.getExceptionMessage(e));
		}

		return j;
	}

	/**
	 * 删除自定义规则
	 */
	@PostMapping(value = "/remove/{id}")
	@ResponseBody
	public Map<String,Object> remove(@PathVariable("id") Long id)
	{
		Map<String,Object> j=new HashMap<String,Object>();
		try {
			int row=dfmCustomTransitionService.deleteDfmCustomTransitionById (id);
			if(row>0){
				j.put("code",0);
				j.put("msg","删除成功");
			}else{
				j.put("code",1);
				j.put("msg","删除失败");
			}
		} catch (Exception e) {
			logger.info("删除自定义规则失败"+ ExceptionUtil.getExceptionMessage(e));
		}

		return j;
	}


}
