package com.zdww.agro.fileCenter.service.impl;

import java.util.List;

import com.zdww.agro.fileCenter.entity.FileQuota;
import com.zdww.agro.fileCenter.mapper.FileQuotaMapper;
import com.zdww.agro.fileCenter.service.IFileQuotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 文件配额管理Service业务层处理
 * 
 * @author tiancy
 * @date 2021-07-23
 */
@Service
public class FileQuotaServiceImpl implements IFileQuotaService
{
    @Autowired
    private FileQuotaMapper fileQuotaMapper;

    /**
     * 查询文件配额管理
     * 
     * @param id 文件配额管理ID
     * @return 文件配额管理
     */
    @Override
    public FileQuota selectFileQuotaById(Long id)
    {
        return fileQuotaMapper.selectFileQuotaById(id);
    }

    /**
     * 查询文件配额管理列表
     * 
     * @param fileQuota 文件配额管理
     * @return 文件配额管理
     */
    @Override
    public List<FileQuota> selectFileQuotaList(FileQuota fileQuota)
    {
        return fileQuotaMapper.selectFileQuotaList(fileQuota);
    }

    /**
     * 新增文件配额管理
     * 
     * @param fileQuota 文件配额管理
     * @return 结果
     */
    @Override
    public int insertFileQuota(FileQuota fileQuota)
    {
        return fileQuotaMapper.insertFileQuota(fileQuota);
    }

    /**
     * 修改文件配额管理
     * 
     * @param fileQuota 文件配额管理
     * @return 结果
     */
    @Override
    public int updateFileQuota(FileQuota fileQuota)
    {
        return fileQuotaMapper.updateFileQuota(fileQuota);
    }

    /**
     * 批量删除文件配额管理
     * 
     * @param ids 需要删除的文件配额管理ID
     * @return 结果
     */
    @Override
    public int deleteFileQuotaByIds(Long[] ids)
    {
        return fileQuotaMapper.deleteFileQuotaByIds(ids);
    }

    /**
     * 删除文件配额管理信息
     * 
     * @param id 文件配额管理ID
     * @return 结果
     */
    @Override
    public int deleteFileQuotaById(Long id)
    {
        return fileQuotaMapper.deleteFileQuotaById(id);
    }
}
