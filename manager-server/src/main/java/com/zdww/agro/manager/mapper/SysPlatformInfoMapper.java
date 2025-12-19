/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2014-2016 abel533@gmail.com
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */

package com.zdww.agro.manager.mapper;


import com.zdww.agro.manager.model.SysPlatformInfo;
import com.zdww.agro.manager.utils.MyMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * @author xuxl
 * @since 2018-01-22 22:17
 */
@Mapper
public interface SysPlatformInfoMapper extends MyMapper<SysPlatformInfo> {
    /**
     * 根据patentId查询平台信息
     * @param parentId
     * @return
     */
    @Select("select * from sys_platform_info where parent_id = #{parentId}")
    List<SysPlatformInfo> findByParentId(@Param("parentId") String parentId);

    /**
     * 根据主键查询平台信息
     * @param id
     * @return
     */
    SysPlatformInfo findByKey(@Param("id") String id);

    /**
     * 分页查询平台信息
     *
     * @param platformId
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getPlatformList(@Param("platformId") String platformId, @Param("pageSize") int pageSize, @Param("start") int start) throws Exception;

    /**
     * 根据行政区划和平台类型查询平台信息
     * @param areaCode
     * @param platformType
     * @return
     */
    SysPlatformInfo findByAreaCodeAndPlatformType(@Param("areaCode") String areaCode, @Param("platformType") String platformType);

    /**
     * 查询平台信息数量
     * @param platformId
     * @return
     * @throws Exception
     */
    Integer getPlatformSize(@Param("platformId") String platformId) throws Exception;

    /**
     * 根据行政区划和参数编码查询平台信息
     * @param platformArea
     * @param paraCode
     * @return
     */
    SysPlatformInfo getPlatformInfoByCode(@Param("platformArea") String platformArea, @Param("paraCode") String paraCode);

    /**
     * 获取应用类别
     *
     * @param platIdList
     * @param platformId
     * @param platFormType
     * @param jhlogotp
     * @param wjhlogotp
     * @param areaCode
     * @return
     */
    List<Map<String, Object>> getApplicationCategory(@Param("platIdList") List<String> platIdList, @Param("platformId") String platformId, @Param("platFormType") String platFormType, @Param("jhlogotp") String jhlogotp, @Param("wjhlogotp") String wjhlogotp, @Param("areaCode") String areaCode,@Param("accountId")String accountId);

    /**
     * 获取应用类型
     *
     * @param platIdList
     * @param platformId
     * @param platFormType
     * @param areaCode
     * @return
     */
    List<Map<String, Object>> getApplicationType(@Param("platIdList") List<String> platIdList, @Param("platformId") String platformId, @Param("platFormType") String platFormType, @Param("areaCode") String areaCode,@Param("accountId")String accountId);

    /**
     * 获取应用
     *
     * @param platIdList
     * @param platformId
     * @param platFormType
     * @param areaCode
     * @param paraCode
     * @return
     */
    List<Map<String, Object>> getFunctions(@Param("platIdList") List<String> platIdList, @Param("platformId") String platformId, @Param("platFormType") String platFormType, @Param("areaCode") String areaCode, @Param("paraCode") String paraCode,@Param("accountId")String accountId,@Param("pageSize")Integer pageSize,@Param("page")Integer page);

    /**
     * 获取首页平台的资源
     *
     * @param platIdList
     * @param platformArea
     * @param paraCode
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getIndexPlatInfoList(@Param("platIdList") List<String> platIdList, @Param("platformArea") String platformArea, @Param("paraCode") String paraCode,@Param("accountId")String accountId) throws Exception;

    /**
     * 根据行政区划查询平台主键集合
     * @param platformArea
     * @return
     */
    List<String> getPlatfromIdList(@Param("platformArea") String platformArea);

    /**
     * 通过父平台id，已授权平台id,行政区划，平台类型获取子平台信息
     *
     * @param platformId
     * @param platIdList
     * @param areaCode
     * @param platformType
     * @return
     * @throws Exception
     */
    List<SysPlatformInfo> getPlatformByParams(@Param("platformId") String platformId, @Param("platIdList") List<String> platIdList, @Param("areaCode") String areaCode, @Param("platformType") String platformType,@Param("accountId")String accountId) throws Exception;

    /**
     * 通过用户id查询已授权的平台ID
     *
     * @param userAcctId
     * @return
     * @throws Exception
     */
    public List<String> getPlatIdList(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 查询平台信息list
     * @param platformId
     * @param roleId
     * @param areaCode
     * @param platformType
     * @return
     * @throws Exception
     */
    List<SysPlatformInfo> getPlatformByParams(@Param("platformId") String platformId, @Param("roleId") String roleId, @Param("areaCode") String areaCode, @Param("platformType") String platformType) throws Exception;

    /**
     * 获取平台授权树的数据
     *
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getTree(@Param("category")String category) throws Exception;

    /**
     * 获取行政区划树的数据
     *
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getAreaTree() throws Exception;


    /**
     * 根据主键删除平台信息
     * @param id
     * @return
     */
    public int deletePlatform(@Param("id") String id);

    /**
     * 判断平台是否与其他功能有关联
     *
     * @param platId
     * @return
     */
    public int hasRelate(@Param("platId") String platId);

    /***
     *平台名称是否重复
     *@author xqlu
     *@modify
     *@date 2018-5-10
     *@param  id
     *@param  name
     * @param parentId
     *@return int
     * @throws Exception
     */
    public int isUnique(@Param("id") String id, @Param("name") String name, @Param("parentId") String parentId) throws Exception;

}
