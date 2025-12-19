package com.zdww.agro.fileCenter.mapper;

import com.zdww.agro.fileCenter.entity.FileQuota;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 文件配额管理Mapper接口
 * 
 * @author tiancy
 * @date 2021-07-23
 */
@Mapper
public interface FileQuotaMapper 
{
    /**
     * 查询文件配额管理
     * 
     * @param id 文件配额管理ID
     * @return 文件配额管理
     */
    public FileQuota selectFileQuotaById(Long id);

    /**
     * 查询文件配额管理列表
     * 
     * @param fileQuota 文件配额管理
     * @return 文件配额管理集合
     */
    public List<FileQuota> selectFileQuotaList(FileQuota fileQuota);

    /**
     * 新增文件配额管理
     * 
     * @param fileQuota 文件配额管理
     * @return 结果
     */
    public int insertFileQuota(FileQuota fileQuota);

    /**
     * 修改文件配额管理
     * 
     * @param fileQuota 文件配额管理
     * @return 结果
     */
    public int updateFileQuota(FileQuota fileQuota);

    /**
     * 删除文件配额管理
     * 
     * @param id 文件配额管理ID
     * @return 结果
     */
    public int deleteFileQuotaById(Long id);

    /**
     * 批量删除文件配额管理
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteFileQuotaByIds(Long[] ids);
}
