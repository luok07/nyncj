package com.zdww.agro.data.controller;

import com.zdww.agro.data.entity.*;
import com.zdww.agro.data.service.*;
import com.zdww.agro.data.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.*;


/**
 * 自定义规则 提供者
 *
 * @author
 * @date 2021-07-24
 */
@RestController
@RequestMapping("/dataAuth")
public class DataAuthController
{
	protected final Logger logger = LoggerFactory.getLogger(this.getClass());
	@Autowired
	private IDataaccessInterfaceService dataaccessInterfaceService;
	@Autowired
	private IDfmCustomTransitionService dfmCustomTransitionService;
	@Autowired
	private IDfmDataStructureService dfmDataStructureService;
	@Autowired
	private IDfmDataPowerService dfmDataPowerService;
	@Autowired
	private IDbSourceService dbSourceService;
	@Autowired
	private RedisTemplate redisTemplate;

	@Autowired
	private IDfmReplaceSensitiveService dfmReplaceSensitiveService;
	int count=0;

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
	 * list
	 */
	@GetMapping(value = "/list/{id}")
	public Map<String,Object> list(@PathVariable("id") Long id,HttpServletRequest request,
					 HttpServletResponse response) {
		//step.1 根据id获取
		Map<String,Object> result=new HashMap<>();
		try {
			String environmentIdentify =request.getParameter("environmentIdentify");
			String page =request.getParameter("page");
			String row =request.getParameter("row");
			if(StringUtils.isEmpty(environmentIdentify)){
				environmentIdentify="测试环境";
			}
			if(StringUtils.isEmpty(page)){
				page="1";
			}
			if(StringUtils.isEmpty(row)){
				row="100";
			}
			DataaccessInterface dataaccessInterface =dataaccessInterfaceService.selectDataaccessInterfaceById(id);
			if("false".equals(dataaccessInterface.getIsValid())){
				Date startDate=dataaccessInterface.getEffStartDate();
				Date endDate=dataaccessInterface.getEffEndDate();
				Date onwDate=new Date();
				if (startDate.getTime()>onwDate.getTime()||onwDate.getTime()>endDate.getTime()){
					result.put("msg","当前日期不在有效日期内");
					return result;
				}
			}
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			//step.2 字段
			String dataSourceId = dataaccessInterface.getDataSourceId();
			DbSource dbSource = dbSourceService.selectDbSourceById(new Long(dataSourceId));
			DfmDataStructure dsWhere = new DfmDataStructure();
			dsWhere.setInterfaceId(id);
			List<DfmDataStructure> dfmDataStructureList=dfmDataStructureService.selectDfmDataStructureList(dsWhere);
			    String selectField="";
				if("mysql".equals(dbSource.getDatabaseType())){
					selectField=dataaccessInterfaceService.getMysql(dfmDataStructureList);
				}else if("sqlserver".equals(dbSource.getDatabaseType())){
					selectField=dataaccessInterfaceService.getSqlserver(dfmDataStructureList);
				}else if("oracle".equals(dbSource.getDatabaseType())){
					selectField=dataaccessInterfaceService.getOracle(dfmDataStructureList);
				}else{
					result.put("code",1);
					result.put("msg","该数据库类型【"+dbSource.getDatabaseType()+"】不支持");
					result.put("data",null);
					return result;
			}
			//参数查询字段（SQL条件语句片段）
			DfmDataPower dpWhere = new DfmDataPower();
			dpWhere.setInterfaceId(id);
			dpWhere.setEnvironmentIdentify(environmentIdentify);
			List<DfmDataPower>	dfmDataPowerList = dfmDataPowerService.selectDfmDataPowerList(dpWhere);
			String whereStr= " where ";
			whereStr+=" 1=1 ";
			Map<String,Object> paramData = new HashMap<String, Object>();
			String[] paramArr=new String[dfmDataPowerList.size()];
			List<Object> paramsList = new ArrayList<Object>();
			for(DfmDataPower df : dfmDataPowerList){
				String ruleField  = df.getRuleField();
				String ruleValue = df.getRuleValue();
				String ruleCondition = df.getRuleCondition();
				//处理条件(以参数方式传入)
				if("like".equals(ruleCondition)){
					whereStr+=" and "+ruleField+" like ?";
					paramsList.add("%"+ruleValue+"%");
				}else if("=".equals(ruleCondition)){
					whereStr+=" and "+ruleField+" = ?";
					paramsList.add(ruleValue);
				}else if("!=".equals(ruleCondition)){
					whereStr+=" and "+ruleField+" <> ?";
					paramsList.add(ruleValue);
				}else if(">".equals(ruleCondition)){
					whereStr+=" and "+ruleField+" > ?";
					paramsList.add(ruleValue);
				}else if(">=".equals(ruleCondition)){
					whereStr+=" and "+ruleField+" >= ?";
					paramsList.add(ruleValue);
				}else if("<".equals(ruleCondition)){
					whereStr+=" and "+ruleField+" < ?";
					paramsList.add(ruleValue);
				}else if("≤".equals(ruleCondition)){
					whereStr+=" and "+ruleField+" <= ?";
					paramsList.add(ruleValue);
				}else if("likeBegin".equals(ruleCondition)){
					whereStr+=" and "+ruleField+"  like ?";
					paramsList.add(ruleValue+"%");
				}else if("likeEnd".equals(ruleCondition)){
					whereStr+=" and "+ruleField+"  like ?";
					paramsList.add("%"+ruleValue);
				}else if("notLike".equals(ruleCondition)){
					whereStr+=" and "+ruleField+"  not like ?";
					paramsList.add(ruleValue+"%");
				}
			}
			//分页
			int p =Integer.valueOf(page);
			int r =Integer.valueOf(row);

			String dbKey=dbSource.getDatabaseType();
			List<Map<String, Object>> resultList=null;
			Long size=0l;
			Map map= null;
			if("".equals(selectField)){
				result.put("code",200);
				result.put("msg","获取数据成功");
				result.put("data",null);
				return result;
			}
			String querySql="select "+selectField.substring(0,selectField.length()-1)+" from "+ dataaccessInterface.getDataTableName()+whereStr;
			Map pageSearchFields= new HashMap();
			resultList= DynamicDBUtil.findList(dbSource,dbKey,SqlUtil.commonCreatePageSql(dbSource,querySql,pageSearchFields,p,r),paramsList);
			System.out.println("querySQL------------------------------------------------------"+querySql);
			result.put("code",200);
			result.put("msg","获取数据成功");
			result.put("data",resultList);
			return result;
		} catch (NumberFormatException | SQLException e) {
			logger.info("获取数据失败"+ ExceptionUtil.getExceptionMessage(e));
			result.put("code",1);
			result.put("msg","获取数据失败，原因："+e.getMessage());
			result.put("data",null);
			return result;
		}
	}
	/**
	 * 加载明细列表[动态报表配置明细]
	 *
	 * @return
	 */
	@GetMapping(value = "/getDfmDataStructureItemList")
	public List<DfmDataStructure> getDfmDataStructureItemList(DataaccessInterface dataaccessInterface) {

		//获取参数
		List<DfmDataStructure> dfmDataStructureItemList = null;
		try {
			Long interfaceId = dataaccessInterface.getInterfaceId();
			//查询-动态报表配置明细
			DfmDataStructure dsWhere =new DfmDataStructure();
			dsWhere.setInterfaceId(interfaceId);
			dfmDataStructureItemList = dfmDataStructureService.selectDfmDataStructureList(dsWhere);
		} catch (Exception e) {
			logger.info("加载明细列表"+ExceptionUtil.getExceptionMessage(e));
		}
		return dfmDataStructureItemList;
	}



	/**
	 * 解析SQL，返回字段集
	 * @param
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@GetMapping(value = "/getFields/{interfaceId}")
	@ResponseBody
	public Object getFields(@PathVariable("interfaceId")Long interfaceId){
		List<Map<String, Object>> fields = null;
		Map reJson = new HashMap<String, Object>();
		try{
			DataaccessInterface dataaccessInterface = dataaccessInterfaceService.selectDataaccessInterfaceById(interfaceId);
			String dataSourceId = dataaccessInterface.getDataSourceId();
			DbSource source = dbSourceService.selectDbSourceById(new Long(dataSourceId));
			fields = dfmDataStructureService.getSqlFields(source,dataaccessInterface.getDataTableName());
		}catch (Exception e) {
		    logger.info("数据源连接失败"+ExceptionUtil.getExceptionMessage(e));
			String errorInfo = "解析失败!<br><br>失败原因：";

			//无法直接捕捉到:java.net.ConnectException异常
			int i = e.getMessage().indexOf("Connection refused: connect");

			if (i != -1) {//非链接异常
				errorInfo += "数据源连接失败.";
			}else{
				errorInfo += "SQL语法错误.";
			}

			reJson.put("code", "1");
			reJson.put("msg", "获取数据失败");
			reJson.put("datas", errorInfo);
			return reJson;
		}
		reJson.put("code", "0");
		reJson.put("msg", "获取数据成功");
		reJson.put("fields", fields);
		return reJson;
	}
}
