package com.zdww.agro.data.controller;

import com.zdww.agro.data.entity.DbSource;
import com.zdww.agro.data.service.IDbSourceService;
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
 * 多数据源管理Controller
 * 
 * @author wumh
 * @date 2021-07-21
 */
@RestController
@RequestMapping("/dbsource")
public class DbSourceController
{
    protected final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private IDbSourceService dbSourceService;

    /**
     * 查询数据源管理列表
     */
    @GetMapping(value = "/dataList")
    @ResponseBody
    public  List<DbSource> dataList(DbSource dbSource){
        List<DbSource> dbSourceLsit=dbSourceService.selectDbSourceList(dbSource);
        return dbSourceLsit;
    }

    /**
     * 新增多数据源管理
     */
    @PostMapping(value = "/add")
    @ResponseBody
    public Map<String,Object> add(@RequestBody DbSource dbSource)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        String driveClass ="";
        String dataSourceUrl ="";
        int row= 0;
        try {
            if("mysql".equals(dbSource.getDatabaseType())){
                driveClass = "com.mysql.jdbc.Driver";
                dataSourceUrl ="jdbc:mysql://"+dbSource.getDatabaseIp()+":"+dbSource.getDatabasePort()+"/"+dbSource.getDatabaseName()+"?useUnicode=true&characterEncoding=UTF-8";
            }else if("sqlserver".equals(dbSource.getDatabaseType())){
                driveClass ="com.microsoft.sqlserver.jdbc.SQLServerDriver";
                dataSourceUrl ="jdbc:sqlserver://"+dbSource.getDatabaseIp()+":"+dbSource.getDatabasePort()+";DatabaseName="+dbSource.getDatabaseName();
            }else if("oracle".equals(dbSource.getDatabaseType())){
                driveClass ="oracle.jdbc.driver.OracleDriver";
                dataSourceUrl ="jdbc:oracle:thin:@"+dbSource.getDatabaseIp()+":"+dbSource.getDatabasePort()+":"+dbSource.getDatabaseName();
            }
            dbSource.setDriveClass(driveClass);
            dbSource.setDataSourceUrl(dataSourceUrl);
            row = dbSourceService.insertDbSource(dbSource);
        } catch (Exception e) {
            logger.info("添加数据源失败"+ ExceptionUtil.getExceptionMessage(e));
        }
        if(row>0){
            j.put("code",0);
            j.put("msg","添加成功");
        }else{
            j.put("code",1);
            j.put("msg","添加失败");
        }

        return j;
    }

    /**
     * 修改多数据源
     */
    @PostMapping(value = "/edit")
    @ResponseBody
    public Map<String,Object> edit(@RequestBody DbSource dbSource)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        String driveClass ="";
        String dataSourceUrl ="";
        try {
            if("mysql".equals(dbSource.getDatabaseType())){
                driveClass = "com.mysql.jdbc.Driver";
                dataSourceUrl ="jdbc:mysql://"+dbSource.getDatabaseIp()+":"+dbSource.getDatabasePort()+"/"+dbSource.getDatabaseName()+"?useUnicode=true&characterEncoding=UTF-8";
            }else if("sqlserver".equals(dbSource.getDatabaseType())){
                driveClass ="com.microsoft.sqlserver.jdbc.SQLServerDriver";
                dataSourceUrl ="jdbc:sqlserver://"+dbSource.getDatabaseIp()+":"+dbSource.getDatabasePort()+";DatabaseName="+dbSource.getDatabaseName();
            }else if("oracle".equals(dbSource.getDatabaseType())){
                driveClass ="oracle.jdbc.driver.OracleDriver";
                dataSourceUrl ="jdbc:oracle:thin:@"+dbSource.getDatabaseIp()+":"+dbSource.getDatabasePort()+":"+dbSource.getDatabaseName();
            }
            dbSource.setDriveClass(driveClass);
            dbSource.setDataSourceUrl(dataSourceUrl);
            int row=dbSourceService.updateDbSource(dbSource);
            if(row>0){
                j.put("code",0);
                j.put("msg","修改成功");
            }else{
                j.put("code",1);
                j.put("msg","修改失败");
            }
        } catch (Exception e) {
            logger.info("修改多数据源失败"+ExceptionUtil.getExceptionMessage(e));
        }

        return j;
    }



    /**
     * 删除多数据源
     * @param dbSource
     */
    @PostMapping(value = "/delData")
    @ResponseBody
    public Map<String,Object> delData(@RequestBody DbSource dbSource)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        try {
            int row=dbSourceService.deleteDbSourceById(dbSource.getId());
            if(row>0){
                j.put("code",0);
                j.put("msg","删除成功");
            }else{
                j.put("code",1);
                j.put("msg","删除失败");
            }
        } catch (Exception e) {
            logger.info("删除多数据源失败"+ExceptionUtil.getExceptionMessage(e));
        }

        return j;
    }

    /**
     * 数据库连接测试
     * @param dbSource
     */
    @PostMapping(value = "/testLink")
    @ResponseBody
    public Map<String,Object> testLink(@RequestBody DbSource dbSource) throws SQLException {
        String driveClass ="";
        String dataSourceUrl ="";
            if("mysql".equals(dbSource.getDatabaseType())){
                driveClass = "com.mysql.jdbc.Driver";
                 dataSourceUrl ="jdbc:mysql://"+dbSource.getDatabaseIp()+":"+dbSource.getDatabasePort()+"/"+dbSource.getDatabaseName()+"?useUnicode=true&characterEncoding=UTF-8";
            }else if("sqlserver".equals(dbSource.getDatabaseType())){
                 driveClass ="com.microsoft.sqlserver.jdbc.SQLServerDriver";
                 dataSourceUrl ="jdbc:sqlserver://"+dbSource.getDatabaseIp()+":"+dbSource.getDatabasePort()+";DatabaseName="+dbSource.getDatabaseName();
            }else if("oracle".equals(dbSource.getDatabaseType())){
               driveClass ="oracle.jdbc.driver.OracleDriver";
               dataSourceUrl ="jdbc:oracle:thin:@"+dbSource.getDatabaseIp()+":"+dbSource.getDatabasePort()+":"+dbSource.getServiceName();
            }
        Map<String,Object> j=new HashMap<String,Object>();
        Connection con = null;
        try {
            Class.forName(driveClass);//加载及注册JDBC驱动程序
            //建立连接对象
            con = DriverManager.getConnection(dataSourceUrl,dbSource.getDatabaseUserName(), dbSource.getDatabasePassword());
           /* DatabaseMetaData meta = con.getMetaData();
            ResultSet rs = meta.getTables(null, null, null,
                    new String[] { "TABLE" });
            while (rs.next()) {
                System.out.println("表名：" + rs.getString(3));
                System.out.println("表所属用户名：" + rs.getString(2));
            }*/
            if(con!=null){
                j.put("msg", "数据库连接成功!!");
                j.put("code", 0);
                con.close();
            }
        } catch (ClassNotFoundException e) {
            logger.info("数据库连接失败"+ExceptionUtil.getExceptionMessage(e));
            j.put("msg", "数据库连接失败!!");
            j.put("code", 1);
            return j;
        } catch (SQLException e) {
            logger.info("数据库连接失败"+ExceptionUtil.getExceptionMessage(e));
            j.put("msg", "数据库连接失败!!");
            j.put("code", 1);
            return j;
        }finally{
            try {
                if(con!=null&&!con.isClosed()){
                    con.close();
                }
            } catch (SQLException e) {
                logger.info("数据库连接失败"+ExceptionUtil.getExceptionMessage(e));
                if(con !=null){
                    con.close();
                }
                j.put("msg", "数据库连接失败!!");
                j.put("code", 1);
            }
        }
        return j;
    }
}

