package com.zdww.agro.data.mapper;

import com.zdww.agro.data.entity.DfmReplaceSensitive;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 字段脱敏规则Mapper接口
 * 
 * @author
 * @date 2021-07-24
 */
@Mapper
public interface DfmReplaceSensitiveMapper 
{
    /**
     * 查询字段脱敏规则
     * 
     * @param id 字段脱敏规则ID
     * @return 字段脱敏规则
     */
    public DfmReplaceSensitive selectDfmReplaceSensitiveById(Long id);

    /**
     * 查询字段脱敏规则列表
     * 
     * @param dfmReplaceSensitive 字段脱敏规则
     * @return 字段脱敏规则集合
     */
    public List<DfmReplaceSensitive> selectDfmReplaceSensitiveList(DfmReplaceSensitive dfmReplaceSensitive);

    /**
     * 新增字段脱敏规则
     * 
     * @param dfmReplaceSensitive 字段脱敏规则
     * @return 结果
     */
    public int insertDfmReplaceSensitive(DfmReplaceSensitive dfmReplaceSensitive);

    /**
     * 修改字段脱敏规则
     * 
     * @param dfmReplaceSensitive 字段脱敏规则
     * @return 结果
     */
    public int updateDfmReplaceSensitive(DfmReplaceSensitive dfmReplaceSensitive);

    /**
     * 删除字段脱敏规则
     * 
     * @param id 字段脱敏规则ID
     * @return 结果
     */
    public int deleteDfmReplaceSensitiveById(Long id);

    /**
     * 批量删除字段脱敏规则
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteDfmReplaceSensitiveByIds(String[] ids);


}
