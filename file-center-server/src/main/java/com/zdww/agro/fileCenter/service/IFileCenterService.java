package com.zdww.agro.fileCenter.service;

import com.zdww.agro.fileCenter.dto.FileVideoDTO;
import com.zdww.agro.fileCenter.entity.FileCenter;
import com.zdww.agro.fileCenter.entity.FileUserRel;


import java.util.List;
import java.util.Map;

/**
 * 文件中心管理Service接口
 *
 * @author tiancy
 * @date 2021-07-23
 */
public interface IFileCenterService
{
    /**
     * 查询文件中心管理
     *
     * @param fileId 文件中心管理ID
     * @return 文件中心管理
     */
    public FileCenter selectFileCenterById(String fileId);

    /**
     * 查询文件中心管理列表
     *
     * @param fileCenter 文件中心管理
     * @return 文件中心管理集合
     */
    public List<FileCenter> selectFileCenterList(FileCenter fileCenter);

    /**
     * 新增文件中心管理
     *
     * @param fileCenter 文件中心管理
     * @return 结果
     */
    public int insertFileCenter(FileCenter fileCenter);

    /**
     * 修改文件中心管理
     *
     * @param fileCenter 文件中心管理
     * @return 结果
     */
    public int updateFileCenter(FileCenter fileCenter);

    /**
     * 批量删除文件中心管理
     *
     * @param fileIds 需要删除的文件中心管理ID
     * @return 结果
     */
    public int deleteFileCenterByIds(Long[] fileIds);

    /**
     * 删除文件中心管理信息
     *
     * @param fileId 文件中心管理ID
     * @return 结果
     */
    public int deleteFileCenterById(String fileId);

    Map<String, Object> getUpLoadStatistics(String year);

    List<Map<String, Object>> getAppDataList();

    List<FileCenter> getFileList(String fileName, String fileType, String uploadDate, String fileBelongType,String mechanismId,Integer pageStart, Integer pageSize,String fileSign);

    int getTotal(String fileName, String fileType, String uploadDate,String fileBelongType,String mechanismId, String fileSign);

    int getYouthFileTotal(String fileName, String fileType, String uploadDate,String fileBelongType);

    List<FileCenter> fileYouthList(String fileName, String fileType, String uploadDate, String fileBelongType,Integer pageStart, Integer pageSize);

    List<FileUserRel> getFileUserRelList(String fileId);

    List<Map<String, Object>> getFileTypeList();

    List<String> getMechanismId(String userId);

    void insertFileUserRel(List<FileUserRel> relList);

    void deleteFileUserRel(String fileId);

    List<FileVideoDTO> getVideoList(String fileName, String paraId, Integer pageStart, Integer pageSize);

    int getVideoTotal(String fileName, String paraId);

    void updateVideoTimeById(String fileId,long videoTime);

    FileCenter selectByFileName(String fileName);


    void convertVideoToM3u8(String groupId,String path,String fileId);


    void copyToFileServer(String groupId,String path,String fileId);

}
