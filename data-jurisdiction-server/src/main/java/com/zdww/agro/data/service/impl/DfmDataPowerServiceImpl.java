package com.zdww.agro.data.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.zdww.agro.data.mapper.DfmDataPowerMapper;
import com.zdww.agro.data.entity.DfmDataPower;
import com.zdww.agro.data.service.IDfmDataPowerService;

/**
 * 数据权限Service业务层处理
 * 
 * @author
 * @date 2021-07-24
 */
@Service
public class DfmDataPowerServiceImpl implements IDfmDataPowerService 
{
    @Autowired
    private DfmDataPowerMapper dfmDataPowerMapper;
    @Autowired
    private RedisTemplate redisTemplate;
    /**
     * 查询数据权限
     * 
     * @param id 数据权限ID
     * @return 数据权限
     */
    @Override
    public DfmDataPower selectDfmDataPowerById(Long id)
    {
        return dfmDataPowerMapper.selectDfmDataPowerById(id);
    }

    /**
     * 查询数据权限列表
     * 
     * @param dfmDataPower 数据权限
     * @return 数据权限
     */
    @Override
    public List<DfmDataPower> selectDfmDataPowerList(DfmDataPower dfmDataPower)
    {
        List<DfmDataPower> dfmDataPowerList=(List<DfmDataPower>)redisTemplate.opsForValue().get("powerList_"+dfmDataPower.getEnvironmentIdentify()+"_"+dfmDataPower.getInterfaceId());
        if (dfmDataPowerList==null){
            dfmDataPowerList= dfmDataPowerMapper.selectDfmDataPowerList(dfmDataPower);
            //放入缓存中
            if(dfmDataPowerList.size()>0){
                redisTemplate.opsForValue().set("powerList_"+dfmDataPower.getEnvironmentIdentify()+"_"+dfmDataPower.getInterfaceId(), dfmDataPowerList, 5, TimeUnit.MINUTES);
            }else{
                List<DfmDataPower> dfmDataPowerListCh=new ArrayList<DfmDataPower>();
                dfmDataPower.setState("000");
                dfmDataPowerListCh.add(dfmDataPower);
                redisTemplate.opsForValue().set("powerList_"+dfmDataPower.getEnvironmentIdentify()+"_"+dfmDataPower.getInterfaceId(), dfmDataPowerListCh, 5, TimeUnit.MINUTES);
            }
        }else if("000".equals(  dfmDataPowerList.get(0).getState())){
            dfmDataPowerList=new ArrayList<DfmDataPower>();
        }
        return dfmDataPowerList;
    }
    @Override
    public List<DfmDataPower> selectPowerList(DfmDataPower dfmDataPower)
    {
        return dfmDataPowerMapper.selectDfmDataPowerList(dfmDataPower);
    }
    /**
     * 新增数据权限
     * 
     * @param dfmDataPower 数据权限
     * @return 结果
     */
    @Override
    public int insertDfmDataPower(DfmDataPower dfmDataPower)
    {
        redisTemplate.delete("powerList_"+dfmDataPower.getEnvironmentIdentify()+"_"+dfmDataPower.getInterfaceId());
        return dfmDataPowerMapper.insertDfmDataPower(dfmDataPower);
    }

    /**
     * 修改数据权限
     * 
     * @param dfmDataPower 数据权限
     * @return 结果
     */
    @Override
    public int updateDfmDataPower(DfmDataPower dfmDataPower)
    {
        redisTemplate.delete("powerList_"+dfmDataPower.getEnvironmentIdentify()+"_"+dfmDataPower.getInterfaceId());
        return dfmDataPowerMapper.updateDfmDataPower(dfmDataPower);
    }



    /**
     * 删除数据权限信息
     * 
     * @param id 数据权限ID
     * @return 结果
     */
    public int deleteDfmDataPowerById(Long id)
    {
        DfmDataPower dfmDataPower=dfmDataPowerMapper.selectDfmDataPowerById(id);
        redisTemplate.delete("powerList_"+dfmDataPower.getEnvironmentIdentify()+"_"+dfmDataPower.getInterfaceId());
        return dfmDataPowerMapper.deleteDfmDataPowerById(id);
    }

    @Override
    public int deleteDfmDataPowerByInterfaceId(Long interfaceId) {
        return dfmDataPowerMapper.deleteDfmDataPowerByInterfaceId(interfaceId);
    }
}
