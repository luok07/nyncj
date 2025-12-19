package com.zdww.agro.data.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import com.zdww.agro.data.entity.*;
import com.zdww.agro.data.mapper.DataaccessInterfaceMapper;
import com.zdww.agro.data.service.IDataaccessInterfaceService;
import com.zdww.agro.data.service.IDfmCustomTransitionService;
import com.zdww.agro.data.service.IDfmDataStructureService;
import com.zdww.agro.data.service.IDfmReplaceSensitiveService;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;


/**
 * 数据访问接口Service业务层处理
 *
 * @author
 * @date 2021-07-23
 */
@Service
public class DataaccessInterfaceServiceImpl implements IDataaccessInterfaceService {
    @Autowired
    private DataaccessInterfaceMapper dataaccessInterfaceMapper;
    @Autowired
    private IDfmCustomTransitionService dfmCustomTransitionService;
    @Autowired
    private IDfmDataStructureService dfmDataStructureService;
    @Autowired
    private IDfmReplaceSensitiveService dfmReplaceSensitiveService;
    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 查询数据访问接口
     *
     * @param interfaceId 数据访问接口ID
     * @return 数据访问接口
     */
    @Override
    public DataaccessInterface selectDataaccessInterfaceById(Long interfaceId) {
        DataaccessInterface dataaccessInterface=(DataaccessInterface)redisTemplate.opsForValue().get("interface_"+interfaceId);
        if (dataaccessInterface==null){
            dataaccessInterface= dataaccessInterfaceMapper.selectDataaccessInterfaceById(interfaceId);
            //放入缓存中
            redisTemplate.opsForValue().set("interface_"+interfaceId, dataaccessInterface, 5, TimeUnit.MINUTES);
        }
        return dataaccessInterface;
    }

    /**
     * 查询数据访问接口列表
     *
     * @param dataaccessInterface 数据访问接口
     * @return 数据访问接口
     */
    @Override
    public List<DataaccessInterface> selectDataaccessInterfaceList(DataaccessInterface dataaccessInterface) {
        return dataaccessInterfaceMapper.selectDataaccessInterfaceList(dataaccessInterface);
    }

    /**
     * 新增数据访问接口
     *
     * @param dataaccessInterface 数据访问接口
     * @return 结果
     */
    @Override
    public int insertDataaccessInterface(DataaccessInterface dataaccessInterface) {
        return dataaccessInterfaceMapper.insertDataaccessInterface(dataaccessInterface);
    }

    /**
     * 修改数据访问接口
     *
     * @param dataaccessInterface 数据访问接口
     * @return 结果
     */
    @Override
    public int updateDataaccessInterface(DataaccessInterface dataaccessInterface) {
        redisTemplate.delete( "interface_"+dataaccessInterface.getInterfaceId());
        return dataaccessInterfaceMapper.updateDataaccessInterface(dataaccessInterface);
    }

    /**
     * 批量删除数据访问接口
     *
     * @param interfaceIds 需要删除的数据访问接口ID
     * @return 结果
     */
    @Override
    public int deleteDataaccessInterfaceByIds(Long[] interfaceIds) {
        return dataaccessInterfaceMapper.deleteDataaccessInterfaceByIds(interfaceIds);
    }

    /**
     * 删除数据访问接口信息
     *
     * @param interfaceId 数据访问接口ID
     * @return 结果
     */
    @Override
    public int deleteDataaccessInterfaceById(Long interfaceId) {
        return dataaccessInterfaceMapper.deleteDataaccessInterfaceById(interfaceId);
    }
    //组装mysql语句
    @Override
    public String getMysql(List<DfmDataStructure> dfmDataStructureList) {
        DfmCustomTransition dtWhere = new DfmCustomTransition();
        List<DfmCustomTransition> dfmCustomTransitionList=(List<DfmCustomTransition>)redisTemplate.opsForValue().get("customTransition");
        if (dfmCustomTransitionList==null){
            dfmCustomTransitionList = dfmCustomTransitionService.selectDfmCustomTransitionList(dtWhere);
            redisTemplate.opsForValue().set("customTransition", dfmCustomTransitionList, 5, TimeUnit.MINUTES);
        }
        List<DfmReplaceSensitive> dfmReplaceSensitiveLsit=(List<DfmReplaceSensitive>)redisTemplate.opsForValue().get("replaceSensitiveLsit");
        if (dfmReplaceSensitiveLsit==null){
            dfmReplaceSensitiveLsit = dfmReplaceSensitiveService.selectDfmReplaceSensitiveList(new DfmReplaceSensitive());
            //放入缓存中
            redisTemplate.opsForValue().set("replaceSensitiveLsit", dfmReplaceSensitiveLsit, 5, TimeUnit.MINUTES);
        }

        String selectField="";
        for(DfmDataStructure ds:dfmDataStructureList) {

            //显示字段
            if ("Y".equals(ds.getIsVisible())) {
                List<DfmCustomTransition> dfmCustomTransitionListch=new ArrayList<DfmCustomTransition>();
                //显示字段、脱敏规则、字符替换
                if(dfmCustomTransitionList.size()>0){
                    for (int i=0;i<dfmCustomTransitionList.size();i++){
                        if(dfmCustomTransitionList.get(i).getFid().equals(ds.getId())){
                            dfmCustomTransitionListch.add(dfmCustomTransitionList.get(i));
                        }
                    }
                }
                //脱敏规则
                if(ds.getReplaceSensitiveId()!=null&&"Y".equals(ds.getIsReplaceSensitive())){
                    DfmReplaceSensitive dfmReplaceSensitive = new DfmReplaceSensitive();
                    if (dfmReplaceSensitiveLsit.size()>0){
                        for(int i=0;i<dfmReplaceSensitiveLsit.size();i++){
                            if(dfmReplaceSensitiveLsit.get(i).getId().equals(ds.getReplaceSensitiveId())){
                                dfmReplaceSensitive=dfmReplaceSensitiveLsit.get(i);
                            }
                        }
                    }
                    Long startReplaceIndex = dfmReplaceSensitive.getStartReplaceIndex();
                    Long endReplaceIndex = dfmReplaceSensitive.getEndReplaceIndex();
                    String replaceValue = dfmReplaceSensitive.getReplaceValue();
                    selectField += " CONCAT(Left(" + ds.getField() + "," + startReplaceIndex + "),'" + replaceValue + "',RIGHT(" + ds.getField() + "," + endReplaceIndex + ")) as " + ds.getField() + ",";
                }
                //自定义转换
                else if (dfmCustomTransitionListch.size() > 0) {
                    selectField += " (case " + ds.getField() + "";
                    for (DfmCustomTransition dt : dfmCustomTransitionList) {
                        selectField += " when '" + dt.getBeforeConversionValue() + "' then '" + dt.getAfterConversionValue() + "'";
                    }
                    selectField += " else " + ds.getField() + " END) as " + ds.getField() + ",";
                } else {
                    selectField += ds.getField() + ",";
                }
            }
        }
        return selectField;
    }
    //组装Sqlserver语句
    @Override
    public String getSqlserver(List<DfmDataStructure> dfmDataStructureList) {
        String selectField="";
        DfmCustomTransition dtWhere = new DfmCustomTransition();
        List<DfmCustomTransition> dfmCustomTransitionList=(List<DfmCustomTransition>)redisTemplate.opsForValue().get("customTransition");
        if (dfmCustomTransitionList==null){
            dfmCustomTransitionList = dfmCustomTransitionService.selectDfmCustomTransitionList(dtWhere);
            redisTemplate.opsForValue().set("customTransition", dfmCustomTransitionList, 5, TimeUnit.MINUTES);
        }
        List<DfmReplaceSensitive> dfmReplaceSensitiveLsit=(List<DfmReplaceSensitive>)redisTemplate.opsForValue().get("replaceSensitiveLsit");
        if (dfmReplaceSensitiveLsit==null){
            dfmReplaceSensitiveLsit = dfmReplaceSensitiveService.selectDfmReplaceSensitiveList(new DfmReplaceSensitive());
            //放入缓存中
            redisTemplate.opsForValue().set("replaceSensitiveLsit", dfmReplaceSensitiveLsit, 5, TimeUnit.MINUTES);
        }
        for(DfmDataStructure ds:dfmDataStructureList) {
            /*DfmCustomTransition dtWhere = new DfmCustomTransition();
            dtWhere.setFid(ds.getId());
            List<DfmCustomTransition> dfmCustomTransitionList = dfmCustomTransitionService.selectDfmCustomTransitionList(dtWhere);*/
        //显示字段
        if("Y".equals(ds.getIsVisible())){
            //显示字段、脱敏规则、字符替换
            List<DfmCustomTransition> dfmCustomTransitionListch=new ArrayList<DfmCustomTransition>();
            //显示字段、脱敏规则、字符替换
            if(dfmCustomTransitionList.size()>0){
                for (int i=0;i<dfmCustomTransitionList.size();i++){
                    if(dfmCustomTransitionList.get(i).getFid().equals(ds.getId())){
                        dfmCustomTransitionListch.add(dfmCustomTransitionList.get(i));
                    }
                }
            }
            //脱敏规则
            if(ds.getReplaceSensitiveId()!=null&&"Y".equals(ds.getIsReplaceSensitive())){
              DfmReplaceSensitive dfmReplaceSensitive = new DfmReplaceSensitive();
              if (dfmReplaceSensitiveLsit.size()>0){
                  for(int i=0;i<dfmReplaceSensitiveLsit.size();i++){
                      if(dfmReplaceSensitiveLsit.get(i).getId().equals(ds.getReplaceSensitiveId())){
                          dfmReplaceSensitive=dfmReplaceSensitiveLsit.get(i);
                      }
                  }
              }
                Long startReplaceIndex  = dfmReplaceSensitive.getStartReplaceIndex();
                Long endReplaceIndex  = dfmReplaceSensitive.getEndReplaceIndex();
                String  replaceValue= dfmReplaceSensitive.getReplaceValue();
                selectField+=" (Left("+ds.getField()+","+startReplaceIndex+")+'"+replaceValue+"'+RIGHT("+ds.getField()+","+endReplaceIndex+")) as "+ds.getField()+",";
            }
            //自定义转换
            else if(dfmCustomTransitionListch.size()>0){
                selectField+=" (case "+ds.getField()+"";
                for(DfmCustomTransition dt:dfmCustomTransitionList){
                    selectField+=" when '"+dt.getBeforeConversionValue()+"' then '"+dt.getAfterConversionValue()+"'";
                }
                selectField+=" else "+ds.getField()+" END) as "+ds.getField()+",";
            }else{
                selectField+=ds.getField()+",";
            }
        }
        }
        return selectField;
    }
    //组装Oracle语句
    @Override
    public String getOracle(List<DfmDataStructure> dfmDataStructureList) {
            String selectField="";
        DfmCustomTransition dtWhere = new DfmCustomTransition();
        List<DfmCustomTransition> dfmCustomTransitionList=(List<DfmCustomTransition>)redisTemplate.opsForValue().get("customTransition");
        if (dfmCustomTransitionList==null){
            dfmCustomTransitionList = dfmCustomTransitionService.selectDfmCustomTransitionList(dtWhere);
            redisTemplate.opsForValue().set("customTransition", dfmCustomTransitionList, 5, TimeUnit.MINUTES);
        }
        List<DfmReplaceSensitive> dfmReplaceSensitiveLsit=(List<DfmReplaceSensitive>)redisTemplate.opsForValue().get("replaceSensitiveLsit");
        if (dfmReplaceSensitiveLsit==null){
            dfmReplaceSensitiveLsit = dfmReplaceSensitiveService.selectDfmReplaceSensitiveList(new DfmReplaceSensitive());
            //放入缓存中
            redisTemplate.opsForValue().set("replaceSensitiveLsit", dfmReplaceSensitiveLsit, 5, TimeUnit.MINUTES);
        }

            for(DfmDataStructure ds:dfmDataStructureList) {
                //显示字段
                if ("Y".equals(ds.getIsVisible())) {
                    List<DfmCustomTransition> dfmCustomTransitionListch=new ArrayList<DfmCustomTransition>();
                    //显示字段、脱敏规则、字符替换
                    if(dfmCustomTransitionList.size()>0){
                        for (int i=0;i<dfmCustomTransitionList.size();i++){
                            if(dfmCustomTransitionList.get(i).getFid()==ds.getId()){
                                dfmCustomTransitionListch.add(dfmCustomTransitionList.get(i));
                            }
                        }
                    }
                    //脱敏规则
                    if(ds.getReplaceSensitiveId()!=null&&"Y".equals(ds.getIsReplaceSensitive())){
                        DfmReplaceSensitive dfmReplaceSensitive = new DfmReplaceSensitive();
                        if (dfmReplaceSensitiveLsit.size()>0){
                            for(int i=0;i<dfmReplaceSensitiveLsit.size();i++){
                                if(dfmReplaceSensitiveLsit.get(i).getId().equals(ds.getReplaceSensitiveId())){
                                    dfmReplaceSensitive=dfmReplaceSensitiveLsit.get(i);
                                }
                            }
                        }
                        Long startReplaceIndex = dfmReplaceSensitive.getStartReplaceIndex();
                        Long endReplaceIndex = dfmReplaceSensitive.getEndReplaceIndex();
                        String replaceValue = dfmReplaceSensitive.getReplaceValue();
                        //selectField+=" CONCAT(CONCAT(Left("+ds.getField()+","+startReplaceIndex+"),'"+replaceValue+"'),RIGHT("+ds.getField()+","+endReplaceIndex+")) as "+ds.getField()+",";
                        selectField += " (substr(" + ds.getField() + ", 0, " + startReplaceIndex + ")||'" + replaceValue + "'||substr(" + ds.getField() + ", -" + endReplaceIndex + ")) as " + ds.getField() + ",";
                    }
                    //自定义转换
                    else if (dfmCustomTransitionListch.size() > 0) {
                        selectField += " (case " + ds.getField() + "";
                        for (DfmCustomTransition dt : dfmCustomTransitionList) {
                            selectField += " when '" + dt.getBeforeConversionValue() + "' then '" + dt.getAfterConversionValue() + "'";
                        }
                        selectField += " else " + ds.getField() + " END) as " + ds.getField() + ",";
                    } else {
                        selectField += ds.getField() + ",";
                    }
                }
            }
        return selectField;
    }


}
