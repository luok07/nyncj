package com.zdww.agro.fileCenter.mapper;

import com.zdww.agro.fileCenter.entity.FileCenter;
import com.zdww.agro.fileCenter.entity.FileUserRel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 文件中心管理Mapper接口
 *
 * @author tiancy
 * @date 2021-07-20
 */
@Mapper
public interface FileCenterMapper {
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
     * 删除文件中心管理
     *
     * @param fileId 文件中心管理ID
     * @return 结果
     */
    public int deleteFileCenterById(String fileId);

    /**
     * 批量删除文件中心管理
     *
     * @param fileIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteFileCenterByIds(Long[] fileIds);

    Map<String, Object> getUpLoadStatistics(@Param("year") String year);

    List<Map<String, Object>> getAppDataList();

    List<FileCenter> getFileList(@Param("fileName") String fileName, @Param("fileType") String fileType,
                                 @Param("uploadDate") String uploadDate, @Param("fileBelongType")String fileBelongType,
                                 @Param("mechanismId")String mechanismId, @Param("pageStart") Integer pageStart,
                                 @Param("pageSize") Integer pageSize,@Param("fileSign") String fileSign);

    int getTotal(@Param("fileName") String fileName, @Param("fileType") String fileType,
                 @Param("uploadDate") String uploadDate,@Param("fileBelongType")String fileBelongType,
                 @Param("mechanismId")String mechanismId,@Param("fileSign") String fileSign);


    List<FileCenter> fileYouthList(@Param("fileName") String fileName, @Param("fileType") String fileType,
                                   @Param("uploadDate") String uploadDate, @Param("fileBelongType")String fileBelongType,
                                   @Param("pageStart") Integer pageStart, @Param("pageSize") Integer pageSize);

    int getYouthFileTotal(@Param("fileName") String fileName, @Param("fileType") String fileType,
                          @Param("uploadDate") String uploadDate,@Param("fileBelongType")String fileBelongType);

    List<FileUserRel> getFileUserRelList(@Param("fileId") String fileId);

    List<Map<String, Object>> getFileTypeList();


    List<String> getMechanismId(@Param("userId") String userId);


    void insertFileUserRel(@Param("relList") List<FileUserRel> relList);

    void deleteFileUserRel(@Param("fileId")String fileId);

    FileCenter selectByFileName(@Param("fileName")String fileName);


    void updateVideoTimeById(@Param("fileId")String fileId,@Param("videoTime")long videoTime);

}
