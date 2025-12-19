package com.zdww.agro.data.controller;

import com.zdww.agro.data.entity.DataaccessInterface;
import com.zdww.agro.data.entity.DbSource;
import com.zdww.agro.data.entity.DfmDataStructure;
import com.zdww.agro.data.service.*;
import com.zdww.agro.data.util.ExceptionUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 数据访问接口Controller
 * 
 * @author
 * @date 2021-07-23
 */
@RestController
@RequestMapping("/dataaccessInterface")
public class DataaccessInterfaceController
{
    protected final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private IDataaccessInterfaceService dataaccessInterfaceService;

    @Autowired
    private IDbSourceService dbSourceService;

    @Autowired
    private IDfmCustomTransitionService dfmCustomTransitionService;
    @Autowired
    private IDfmDataStructureService dfmDataStructureService;
    @Autowired
    private IDfmDataPowerService dfmDataPowerService;

    /**
     * 查询数据接口列表
     * @param dataaccessInterface
     */
    @GetMapping(value = "/dataList")
    @ResponseBody
    public List<DataaccessInterface> dataList(DataaccessInterface dataaccessInterface){
        List<DataaccessInterface> dataaccessInterfaceList= null;
        try {
            dataaccessInterfaceList = dataaccessInterfaceService.selectDataaccessInterfaceList(dataaccessInterface);
        } catch (Exception e) {
            logger.info("查询数据接口列表失败"+ExceptionUtil.getExceptionMessage(e));
        }
        return dataaccessInterfaceList;
    }

    /**
     * 新增数据接口
     * @param dataaccessInterface
     */
    @PostMapping(value = "/add")
    @ResponseBody
    public Map<String,Object> add(@RequestBody DataaccessInterface dataaccessInterface)
    {
        Map<String,Object> j=new HashMap<String,Object>();
//        int i=(int)(Math.random()*100);
//        dataaccessInterface.setInterfaceAddress("/service/dataAuth/"+i);
        int row= 0;
        try {
            dataaccessInterface.setRnturnDataFormat("JSON");
            row = dataaccessInterfaceService.insertDataaccessInterface(dataaccessInterface);
            dataaccessInterface.setInterfaceAddress("/dataAuth/list/"+dataaccessInterface.getInterfaceId());
            dataaccessInterfaceService.updateDataaccessInterface(dataaccessInterface);
            DbSource dbSource = dbSourceService.selectDbSourceById(new Long(dataaccessInterface.getDataSourceId()));
            List<Map<String,Object>> fieldList = dfmDataStructureService.getSqlFields(dbSource,dataaccessInterface.getDataTableName());
            for(Map<String,Object> map : fieldList){
                String NAME = map.get("NAME")+"";
                String comments = map.get("comments")+"";
                String jdbcType = map.get("jdbcType")+"";
                DfmDataStructure ds = new DfmDataStructure();
                ds.setInterfaceId(dataaccessInterface.getInterfaceId());
                ds.setField(NAME);
                ds.setFieldRemarks(comments);
                ds.setIsReplaceSensitive("N");
                ds.setIsVisible("Y");
                dfmDataStructureService.insertDfmDataStructure(ds);
            }
        } catch (NumberFormatException | SQLException e) {
            logger.info("添加数据接口"+ExceptionUtil.getExceptionMessage(e));
        }

        if(row>0){
            j.put("code",0);
            j.put("id",dataaccessInterface.getInterfaceId());
            j.put("msg","添加成功");

        }else{
            j.put("code",1);
            j.put("msg","添加失败");
        }

        return j;
    }


    /**
     * 修改数据接口
     * @param dataaccessInterface
     */
    @PostMapping(value = "/edit")
    @ResponseBody
    public Map<String,Object> edit(@RequestBody DataaccessInterface dataaccessInterface)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        int row= 0;
        try {
            row = dataaccessInterfaceService.updateDataaccessInterface(dataaccessInterface);
        } catch (Exception e) {
           logger.info("修改数据接口失败"+ExceptionUtil.getExceptionMessage(e));
        }
        if(row>0){
            j.put("code",0);
            j.put("msg","修改成功");
        }else{
            j.put("code",1);
            j.put("msg","修改失败");
        }

        return j;
    }

    /**
     * 删除数据接口
     */
    @PostMapping(value = "/delData")
    @ResponseBody
    public Map<String,Object> delData(@RequestBody DataaccessInterface dataaccessInterface)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        int row= 0;
        try {
            //根据数据表id获取字段ids
            Long[] ids = dfmDataStructureService.getAllStructureIdByInterfaceId(dataaccessInterface.getInterfaceId());
            //根据数据表id删除字段
            dfmDataStructureService.delStructureIdByInterfaceId(dataaccessInterface.getInterfaceId());
            //根据字段ids删除字段自定义配置
            if(ids.length>0){
                dfmCustomTransitionService.delTransitionByIds(ids);
            };
            //根据数据表id删除字段查询条件
           dfmDataPowerService.deleteDfmDataPowerByInterfaceId(dataaccessInterface.getInterfaceId());
            //删除接口
            row = dataaccessInterfaceService.deleteDataaccessInterfaceById(dataaccessInterface.getInterfaceId());
        if(row>0){
            j.put("code",0);
            j.put("msg","删除成功");
        }else{
            j.put("code",1);
            j.put("msg","删除失败");
        }
        } catch (Exception e) {
            logger.info("删除数据接口失败"+ExceptionUtil.getExceptionMessage(e));
        }
        return j;
    }


    /**
     * 根据id获取数据源
     * @param dataId
     */
    @GetMapping("/getDataSource/{dataId}")
    @ResponseBody
    public List<Map<String,Object>> getDataSource(@PathVariable("dataId") Long dataId)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        List<Map<String,Object>> labelList= null;
        try {
            DbSource dbSource=dbSourceService.selectDbSourceById(dataId);
            labelList = getTableName(dbSource);
        } catch (Exception e) {
            logger.info("根据id获取数据源失败"+ ExceptionUtil.getExceptionMessage(e));
        }
        return labelList;
    }


    /**
     * 获取数据库表名
     */
    @GetMapping("/getTableName")
    @ResponseBody
    public List<Map<String,Object>> getTableName(DbSource dbSource)
    {
        Connection con = null;
        List<Map<String,Object>> labelList=new ArrayList<Map<String,Object>>();
        try {
            Class.forName(dbSource.getDriveClass());
            con = dbSourceService.connectDatabase(dbSource);
            DatabaseMetaData meta = con.getMetaData();
            ResultSet rs=null;
            if("oracle".equals(dbSource.getDatabaseType())){
                rs = meta.getTables(null, dbSource.getDatabaseName(), null, new String[] { "TABLE" });
                while (rs.next()) {
                        Map<String,Object> resuls=new HashMap<>();
                        resuls.put("label",rs.getString("TABLE_NAME"));
                        resuls.put("value",rs.getString("TABLE_NAME"));
                        labelList.add(resuls);
                }
            }else{
                rs = meta.getTables(null, null, null,
                        new String[] { "TABLE" });
                while (rs.next()) {
                  //  System.out.println("表所属数据库: "+rs.getString("TABLE_CAT"));
                    if(rs.getString("TABLE_CAT").equals(dbSource.getDatabaseName())){
                        Map<String,Object> resuls=new HashMap<>();
                        resuls.put("label",rs.getString("TABLE_NAME"));
                        resuls.put("value",rs.getString("TABLE_NAME"));
                        labelList.add(resuls);
                    }
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            logger.info("获取数据库表名失败"+ ExceptionUtil.getExceptionMessage(e));
        }
        return labelList;
    }

}
