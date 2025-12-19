package com.zdww.agro.fileCenter.controller;


import java.io.*;
import java.net.SocketTimeoutException;
import java.util.*;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson.JSON;
import com.github.tobato.fastdfs.domain.conn.FdfsWebServer;
import com.github.tobato.fastdfs.domain.fdfs.StorePath;
import com.github.tobato.fastdfs.exception.FdfsIOException;
import com.github.tobato.fastdfs.service.AppendFileStorageClient;
import com.github.tobato.fastdfs.service.FastFileStorageClient;
import com.zdww.agro.fileCenter.dto.FileVideoDTO;
import com.zdww.agro.fileCenter.dto.MultipartFileDTO;
import com.zdww.agro.fileCenter.config.RedisUtil;
import com.zdww.agro.fileCenter.core.BaseController;
import com.zdww.agro.fileCenter.core.utils.*;
import com.zdww.agro.fileCenter.entity.*;
import com.zdww.agro.fileCenter.service.*;
import com.zdww.agro.utils.TimeHelper;
import com.zdww.agro.utils.UUIDTool;
import org.apache.commons.lang.StringUtils;
import org.jodconverter.DocumentConverter;
import org.jodconverter.document.DefaultDocumentFormatRegistry;
import org.jodconverter.document.DocumentFormat;
import org.jodconverter.office.OfficeException;
import org.jodconverter.office.OfficeManager;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import static com.zdww.agro.fileCenter.utils.Base64DecodeMultipartFile.base64Convert;


/**
 * 文件中心管理Controller
 *
 * @author tiancy
 * @date 2021-07-20
 */
@RestController
@RequestMapping("/fileCenter")
public class FileCenterController extends BaseController {

    private final Long cacheTime = 60 * 60 * 24L;
    @Autowired
    private IFileCenterService fileCenterService;

    @Autowired
    private IFileQuotaService fileQuotaService;

    @Autowired
    private IFileJournalService fileJournalService;

    @Autowired
    private IFileM3u8LogService fileM3u8LogService;
    @Autowired
    AppendFileStorageClient appendFileStorageClient;
    @Autowired
    private FastFileStorageClient fastFileStorageClient;
    //获取存储服务器的请求URL
    @Autowired
    private FdfsWebServer fdfsWebServer;
    @Resource
    private RedisUtil redisUtil;

    @Autowired
    private DocumentConverter documentConverter;

    @Autowired
    private OfficeManager officeManager;

    //文件大小
    @Value("${fdfs.max-file-size}")
    public Double maxFileSize;


    private static Map<String,FileQuota> fileQuotaMap = new HashMap<>();


    private static final Map<String, DocumentFormat> typeMap = new HashMap<String, DocumentFormat>();
    static {
        typeMap.put("DOC", DefaultDocumentFormatRegistry.DOC);
        typeMap.put("CSV", DefaultDocumentFormatRegistry.CSV);
        typeMap.put("DOCX", DefaultDocumentFormatRegistry.DOCX);
        typeMap.put("HTML", DefaultDocumentFormatRegistry.HTML);
        typeMap.put("ODG", DefaultDocumentFormatRegistry.ODG);
        typeMap.put("ODP", DefaultDocumentFormatRegistry.ODP);
        typeMap.put("ODS", DefaultDocumentFormatRegistry.ODS);
        typeMap.put("ODT", DefaultDocumentFormatRegistry.ODT);
        typeMap.put("OTG", DefaultDocumentFormatRegistry.OTG);
        typeMap.put("OTP", DefaultDocumentFormatRegistry.OTP);
        typeMap.put("OTS", DefaultDocumentFormatRegistry.OTS);
        typeMap.put("OTT", DefaultDocumentFormatRegistry.OTT);
        typeMap.put("PDF", DefaultDocumentFormatRegistry.PDF);
        typeMap.put("PNG", DefaultDocumentFormatRegistry.PNG);
        typeMap.put("PPT", DefaultDocumentFormatRegistry.PPT);
        typeMap.put("PPTX", DefaultDocumentFormatRegistry.PPTX);
        typeMap.put("RTF", DefaultDocumentFormatRegistry.RTF);
        typeMap.put("SVG", DefaultDocumentFormatRegistry.SVG);
        typeMap.put("SWF", DefaultDocumentFormatRegistry.SWF);
        typeMap.put("SXC", DefaultDocumentFormatRegistry.SXC);
        typeMap.put("SXI", DefaultDocumentFormatRegistry.SXI);
        typeMap.put("SXW", DefaultDocumentFormatRegistry.SXW);
        typeMap.put("TSV", DefaultDocumentFormatRegistry.TSV);
        typeMap.put("TXT", DefaultDocumentFormatRegistry.TXT);
        typeMap.put("WPD", DefaultDocumentFormatRegistry.WPD);
        typeMap.put("XLS", DefaultDocumentFormatRegistry.XLS);
        typeMap.put("XLSX", DefaultDocumentFormatRegistry.XLSX);
    }



    /**
     * 查询文件中心管理列表
     */
    @GetMapping("/fileList")
    public TableDataInfo list(FileCenter fileCenter) {
        startPage();
        List<FileCenter> list = fileCenterService.selectFileCenterList(fileCenter);
        return getDataTable(list);
    }
    /**
     * 获取文件类型列表
     */
    @RequestMapping("/getFileTypeList")
    public PageResult getFileTypeList() {
        PageResult pageResult = new PageResult();
        try {
            List<Map<String, Object>> list = fileCenterService.getFileTypeList();
            pageResult.setData(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return pageResult;
    }

    /**
     * 新查询文件中心管理列表
     */
    @GetMapping("/fileListNew")
    public PageResult getFileList(String fileName, String fileType, String uploadDate,String fileBelongType,String mechanismId,
                                                 Integer pageStart, Integer pageSize, String fileSign) {
        PageResult pageResult = new PageResult();
        try {
            List<FileCenter> dataList = fileCenterService.getFileList(fileName, fileType, uploadDate,fileBelongType, mechanismId,pageStart*pageSize, pageSize, fileSign);
            List<FileCenter> fileList = new ArrayList<>();
            if(!CollectionUtils.isEmpty(dataList)){
                for(FileCenter fileCenter : dataList){
                    FileCenter fileCenterVO = new FileCenter();
                    BeanUtils.copyProperties(fileCenter,fileCenterVO);
                    int size = 0;
                    String unit = Constants.FILE_SIZE_KB;
                    if(Integer.valueOf(fileCenter.getFileSize()) > 1 * 1024 * 1024){//转换为MB
                        size = (int)Math.ceil(Double.parseDouble(fileCenter.getFileSize()) / 1024 / 1024);
                        unit = Constants.FILE_SIZE_MB;
                    }else{//转换为KB
                        size = (int)Math.ceil(Double.parseDouble(fileCenter.getFileSize()) / 1024);
                    }
                    fileCenterVO.setFileSize(size+unit);
                    fileList.add(fileCenterVO);
                    //dataMap.put("fileSize",size+unit);
                    //dataMap.put("uploadDate",TimestampToString(dataMap.get("uploadDate").toString()));
                }
            }
            int total = fileCenterService.getTotal(fileName, fileType, uploadDate,fileBelongType,mechanismId,fileSign);
            pageResult.setData(fileList);
            pageResult.setTotalCount(total);
        } catch (Exception e) {
            logger.info("获取文件列表异常{}",e.getMessage());
        }
        return pageResult;
    }


    @GetMapping("/fileYouthList")
    public PageResult fileYouthList(String fileName, String fileType, String uploadDate,String fileBelongType,
                                  Integer pageStart, Integer pageSize) {
        PageResult pageResult = new PageResult();
        try {
            List<FileCenter> dataList = fileCenterService.fileYouthList(fileName, fileType, uploadDate,fileBelongType, pageStart*pageSize, pageSize);
            List<FileCenter> fileList = new ArrayList<>();
            if(!CollectionUtils.isEmpty(dataList)){
                for(FileCenter fileCenter : dataList){
                    FileCenter fileCenterVO = new FileCenter();
                    BeanUtils.copyProperties(fileCenter,fileCenterVO);
                    int size = 0;
                    String unit = Constants.FILE_SIZE_KB;
                    if(Integer.valueOf(fileCenter.getFileSize()) > 1 * 1024 * 1024){//转换为MB
                        size = (int)Math.ceil(Double.parseDouble(fileCenter.getFileSize()) / 1024 / 1024);
                        unit = Constants.FILE_SIZE_MB;
                    }else{//转换为KB
                        size = (int)Math.ceil(Double.parseDouble(fileCenter.getFileSize()) / 1024);
                    }
                    fileCenterVO.setFileSize(size+unit);
                    List<FileUserRel> fileUserRelList = fileCenterService.getFileUserRelList(fileCenter.getFileId());
                    if(CollectionUtils.isEmpty(fileUserRelList)){
                        fileUserRelList = new ArrayList<>();
                    }
                    fileCenterVO.setFileUserRelList(fileUserRelList);
                    fileList.add(fileCenterVO);
                }
            }
            int total = fileCenterService.getYouthFileTotal(fileName, fileType, uploadDate,fileBelongType);
            pageResult.setData(fileList);
            pageResult.setTotalCount(total);
        } catch (Exception e) {
            logger.info("获取文件列表异常{}",e.getMessage());
        }
        return pageResult;
    }

    @GetMapping("/getVideoList")
    public PageResult getVideoList(String fileName, String paraId, Integer pageStart, Integer pageSize) {
        PageResult pageResult = new PageResult();
        try {
            List<FileVideoDTO> dataList = fileCenterService.getVideoList(fileName, paraId, pageStart*pageSize, pageSize);
            List<FileVideoDTO> fileList = new ArrayList<>();
            if(!CollectionUtils.isEmpty(dataList)){
                for(FileVideoDTO fileVideoDTO : dataList){
                    FileVideoDTO fileVideoDTONew = new FileVideoDTO();
                    BeanUtils.copyProperties(fileVideoDTO,fileVideoDTONew);
                    int size = 0;
                    String unit = Constants.FILE_SIZE_KB;
                    if(Integer.valueOf(fileVideoDTO.getFileSize()) > 1 * 1024 * 1024){//转换为MB
                        size = (int)Math.ceil(Double.parseDouble(fileVideoDTO.getFileSize()) / 1024 / 1024);
                        unit = Constants.FILE_SIZE_MB;
                    }else{//转换为KB
                        size = (int)Math.ceil(Double.parseDouble(fileVideoDTO.getFileSize()) / 1024);
                    }

                    fileVideoDTONew.setFileSize(size+unit);
                    fileList.add(fileVideoDTONew);
                    //dataMap.put("fileSize",size+unit);
                    //dataMap.put("uploadDate",TimestampToString(dataMap.get("uploadDate").toString()));
                }
            }
            int total = fileCenterService.getVideoTotal(fileName, paraId);
            pageResult.setData(fileList);
            pageResult.setTotalCount(total);
        } catch (Exception e) {
            logger.info("获取视频文件列表异常{}",e.getMessage());
        }
        return pageResult;
    }
    /**
     * 上传文件
     */
    @PostMapping("/upLoad")
    @Transactional(rollbackFor={RuntimeException.class, Exception.class})
    public AjaxResult upLoad(@RequestBody MultipartFile file, HttpServletRequest request) {
        String AppId = request.getHeader("appCode");
        String fileBelongType = request.getHeader("fileBelongType");
        String mechanismList = request.getHeader("mechanismList");
        String fileThemeId = request.getHeader("fileThemeId");
        String isVideo = request.getHeader("isVideo");
        FileCenter fileCenter = new FileCenter();
        FileInputStream inputStream = null;
        try {
            AjaxResult ajaxResult = validate(file,AppId);
            if((int)ajaxResult.get("code") == 1){
                return ajaxResult;
            }
            FileQuota fileQuota = (FileQuota)ajaxResult.get("data");
            Long fileSize = file.getSize();
            File files = FastDfsApiOpr.multipartFileToFile(file);
            inputStream = new FileInputStream(files);
            String fileName = files.getName();
            String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
            String fileExtName = FileUtil.extName(files);
            StorePath storePath = fastFileStorageClient.uploadFile(inputStream,fileSize,fileExtName,null);
            //文件上传完成后删除临时文件
            FastDfsApiOpr.delteTempFile(files);
            fileQuotaService.updateFileQuota(fileQuota);

            //updateFileCapacity(file,AppId);//更新存储空间占用量
            FileJournal fileJournal = new FileJournal();
            fileJournal.setFileName(fileName);
            fileJournal.setFileSize(fileSize + "");
            fileJournal.setFileUnit("b");
            fileJournal.setAppId(AppId);
            fileJournal.setFielPath(storePath.getPath());
            fileJournal.setGroupId(storePath.getGroup());
            fileJournal.setUdIdentification("上传");
            fileJournal.setUdDate(new Date());
            fileJournalService.insertFileJournal(fileJournal);
            fileCenter.setFileId(UUIDTool.getUUID());


            fileCenter.setFileName(fileName);
            fileCenter.setFileSize(fileSize + "");
            fileCenter.setFileType(fileType);
            fileCenter.setFileBelongType(fileBelongType);
            fileCenter.setFileAddress(storePath.getPath());
            fileCenter.setFileGroupId(storePath.getGroup());
            fileCenter.setAppId(AppId);
            fileCenter.setUploadDate(TimeHelper.getCurrentTime());
            fileCenter.setIsVideo(isVideo);
            fileCenter.setFileThemeId(fileThemeId);
            fileCenterService.insertFileCenter(fileCenter);
            //如果是上传文件需要保存部门及人员
            if(!Constants.FILE_IS_VIDEO.equals(isVideo) && !StringUtils.isEmpty(mechanismList)){
                List<FileUserRel> relList = JSON.parseArray(mechanismList,FileUserRel.class);
                for(FileUserRel fileUserRel : relList){
                    fileUserRel.setFileId(fileCenter.getFileId());
                }
                fileCenterService.insertFileUserRel(relList);
            }else{
                fileCenterService.copyToFileServer(storePath.getGroup(),storePath.getPath(),fileCenter.getFileId());
            }

        } catch (Exception e) {
            logger.info("文件上传保存异常" + ExceptionUtil.getExceptionMessage(e));
        }finally {
            if(inputStream != null){
                try{
                    inputStream.close();
                }catch (IOException e1){
                    logger.info("流关闭异常" +e1);
                }

            }
        }
        return new AjaxResult(200,"上传成功",fileCenter.getFileId());
    }

    @PostMapping(value ="/upLoadVideo",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Transactional(rollbackFor={RuntimeException.class, Exception.class})
    public AjaxResult upLoadVideo(MultipartFileDTO multipartFileDTO, HttpServletRequest request,HttpServletResponse response) {
        String AppId = request.getHeader("appCode");
        String fileThemeId = request.getHeader("fileThemeId");
        long chunk = multipartFileDTO.getChunkNumber();
        long totalChunk = multipartFileDTO.getTotalChunks();
        long chunkSize = multipartFileDTO.getChunkSize();
        long historyUpload = (chunk - 1) * chunkSize;
        String md5 = multipartFileDTO.getIdentifier();
        MultipartFile file = multipartFileDTO.getFile();
        String fileName = FileUtil.extName(file.getOriginalFilename());
        String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
        StorePath path = null;
        String groundPath;
        try {

            if (chunk == 1) {
                AjaxResult ajaxResult = validate(file,AppId);
                if((int)ajaxResult.get("code") == 1){
                    return ajaxResult;
                }
                FileQuota fileQuota = (FileQuota)ajaxResult.get("data");
                fileQuotaMap.put(file.getOriginalFilename(),fileQuota);
                path = appendFileStorageClient.uploadAppenderFile(UpLoadConstant.DEFAULT_GROUP, file.getInputStream(),
                        file.getSize(), fileName);
                if (path == null) {
                    return new AjaxResult(500,"上传第一个就错了",null);
                } else {
                    redisUtil.set(UpLoadConstant.uploadChunkNum + md5, 1, cacheTime);
                    //return new AjaxResult(200,"上传成功",null);
                }
                groundPath = path.getPath();
                redisUtil.set(UpLoadConstant.fastDfsPath + md5, groundPath, cacheTime);

            } else {
                groundPath = (String) redisUtil.get(UpLoadConstant.fastDfsPath + md5);
                appendFileStorageClient.modifyFile(UpLoadConstant.DEFAULT_GROUP, groundPath, file.getInputStream(),
                        file.getSize(), historyUpload);
                Integer chunkNum = (Integer) redisUtil.get(UpLoadConstant.uploadChunkNum + md5);
                chunkNum = chunkNum + 1;
                redisUtil.set(UpLoadConstant.uploadChunkNum + md5, chunkNum, cacheTime);
            }
            Integer num = (Integer) redisUtil.get(UpLoadConstant.uploadChunkNum + md5);
            if (totalChunk == num) {
                new AjaxResult(200,"上传成功",groundPath);
                redisUtil.remove(UpLoadConstant.uploadChunkNum + md5);
                redisUtil.remove(UpLoadConstant.fastDfsPath + md5);
                //保存文件信息
                FileQuota fileQuota = fileQuotaMap.get(file.getOriginalFilename());
                fileQuotaService.updateFileQuota(fileQuota);
                //updateFileCapacity(file,AppId);//更新存储空间占用量
                FileJournal fileJournal = new FileJournal();
                fileJournal.setFileName(file.getOriginalFilename());
                fileJournal.setFileSize(chunkSize * multipartFileDTO.getTotalChunks() + "");
                fileJournal.setFileUnit("b");
                fileJournal.setAppId(AppId);
                //fileJournal.setAppName(fileQuota.getAppName());
                fileJournal.setFielPath(groundPath);
                fileJournal.setGroupId(UpLoadConstant.DEFAULT_GROUP);
                fileJournal.setUdIdentification("上传");
                fileJournal.setUdDate(new Date());
                fileJournalService.insertFileJournal(fileJournal);
                FileCenter fileCenter = new FileCenter();
                fileCenter.setFileId(UUIDTool.getUUID());
                fileCenter.setFileName(file.getOriginalFilename());
                fileCenter.setFileSize(chunkSize * multipartFileDTO.getTotalChunks() + "");
                fileCenter.setFileType(fileType);
                fileCenter.setFileAddress(groundPath);
                fileCenter.setFileGroupId(UpLoadConstant.DEFAULT_GROUP);
                fileCenter.setAppId(AppId);
                //fileCenter.setAppName(fileQuota.getAppName());
                fileCenter.setUploadDate(TimeHelper.getCurrentTime());
                fileCenter.setIsVideo(Constants.FILE_IS_VIDEO);
                fileCenter.setFileThemeId(fileThemeId);
                fileCenterService.insertFileCenter(fileCenter);
                //fileQuotaMap.remove(file.getOriginalFilename());
                //fileCenterService.convertVideoToM3u8(UpLoadConstant.DEFAULT_GROUP,groundPath,fileCenter.getFileId());
                fileCenterService.copyToFileServer(UpLoadConstant.DEFAULT_GROUP,groundPath,fileCenter.getFileId());
            }

        } catch (FdfsIOException | SocketTimeoutException e) {
            response.setStatus(500);
            return new AjaxResult(407,"重新发送",null);
        }catch (Exception e) {
            logger.info("文件上传保存异常" + ExceptionUtil.getExceptionMessage(e));
            redisUtil.remove(UpLoadConstant.uploadChunkNum + md5);
            redisUtil.remove(UpLoadConstant.fastDfsPath + md5);
            response.setStatus(500);
            return new AjaxResult(407,"上传失败",null);
        }
        return new AjaxResult(200,"上传成功",null);
    }

    private void updateFileCapacity(MultipartFile file,String AppId){
        Long fileSize = file.getSize();
        FileQuota fileQuota = new FileQuota();
        fileQuota.setAppId(AppId);
        List<FileQuota> fileQuotaList = fileQuotaService.selectFileQuotaList(fileQuota);
        if(!CollectionUtils.isEmpty(fileQuotaList)){
            fileQuota = fileQuotaList.get(0);
        }
        if("MB".equals(fileQuota.getCapacityUnit())){
            Long surplus = fileQuota.getSurplus();
            surplus = surplus * 1024 * 1024;
            long totalCapacity = fileQuota.getTotalCapacity() * 1024 * 1024;
            Long thisSurplus = (surplus - fileSize) / 1024 / 1024;
            long usedQuantity = totalCapacity / 1024 / 1024 - thisSurplus;
            fileQuota.setUsedQuantity(usedQuantity);
            fileQuotaService.updateFileQuota(fileQuota);
        }
    }
    public AjaxResult validate(MultipartFile file,String AppId) {
        FileCenter fileCenter = fileCenterService.selectByFileName(file.getOriginalFilename());
        if(fileCenter != null){
            return new AjaxResult(1,"该文件已上传",null);
        }
        Long fileSize = file.getSize();
        boolean bool = FastDfsApiOpr.checkFileSize(fileSize, maxFileSize);
        if (!bool) {
            return new AjaxResult(1,"超出文件大小上传限度，最多可上传"+maxFileSize+"MB的文件",null);
        }
        FileQuota fileQuota = new FileQuota();
        fileQuota.setAppId(AppId);
        List<FileQuota> fileQuotaList = fileQuotaService.selectFileQuotaList(fileQuota);
        if (fileQuotaList.size() == 0) {
            return new AjaxResult(1,"请先给APP配额",null);
        }
        fileQuota = fileQuotaList.get(0);
        if ("MB".equals(fileQuota.getCapacityUnit())) {
            Long surplus = fileQuota.getSurplus();
            surplus = surplus * 1024 * 1024;
            if (fileSize > surplus) {
                return new AjaxResult(1,"上传文件超过配额的剩余容量",null);
            }
            long totalCapacity = fileQuota.getTotalCapacity() * 1024 * 1024;
            Long thisSurplus = (surplus - fileSize) / 1024 / 1024;
            long usedQuantity = totalCapacity / 1024 / 1024 - thisSurplus;
            fileQuota.setUsedQuantity(usedQuantity);
            fileQuota.setSurplus(thisSurplus);
        }
        return new AjaxResult(2,"校验通过",fileQuota);
    }
    /**
     * 修改文件中心管理
     */
    @PutMapping
    public AjaxResult edit(@RequestBody FileCenter fileCenter) {
        return toAjax(fileCenterService.updateFileCenter(fileCenter));
    }

    /**
     * 删除文件中心管理
     */
    @GetMapping("/remove/{fileId}")
    public AjaxResult remove(@PathVariable String fileId) {
        try {
            FileCenter fileCenter = fileCenterService.selectFileCenterById(fileId);
            if (fileCenter != null) {
                fastFileStorageClient.deleteFile(fileCenter.getFileGroupId(),fileCenter.getFileAddress());
                logger.info("文件已删除");
            }
            FileJournal fileJournal = new FileJournal();
            fileJournal.setFileName(fileCenter.getFileName());
            fileJournal.setFileSize(fileCenter.getFileSize());
            fileJournal.setFileUnit("b");
            fileJournal.setAppId(fileCenter.getAppId());
            fileJournal.setAppName(fileCenter.getAppName());
            fileJournal.setFielPath(fileCenter.getFileAddress());
            fileJournal.setGroupId(fileCenter.getFileGroupId());
            fileJournal.setUdIdentification("删除");
            fileJournal.setUdDate(new Date());
            fileJournalService.insertFileJournal(fileJournal);

            if(Constants.FILE_IS_VIDEO.equals(fileCenter.getIsVideo())){
                fileM3u8LogService.deleteByFileId(fileId);
                if(null != fileCenter.getM3u8Path()){
                    String path = fileCenter.getM3u8Path();
                    File file = new File(path);
                    if(file.exists()){
                        String[] cmd = new String[] { "/bin/sh", "-c", "rm -rf "+path };
                        try{
                            Process process = Runtime.getRuntime().exec(cmd);
                        }catch(IOException e){
                            logger.info("转换文件m3u8删除异常" + ExceptionUtil.getExceptionMessage(e));
                        }
                        logger.info("m3u8文件已删除===========");
                    }
                }
            }else{
                fileCenterService.deleteFileUserRel(fileId);
            }
        } catch (Exception e) {
            logger.info("文件删除异常" + ExceptionUtil.getExceptionMessage(e));
        }
        return toAjax(fileCenterService.deleteFileCenterById(fileId));
    }


    /**
     * 通过id
     * 下载文件
     */
    @GetMapping("/checkFile/{id}")
    public AjaxResult checkFile(@PathVariable("id") String id) {
        AjaxResult j = new AjaxResult();
        FileCenter fileCenter = fileCenterService.selectFileCenterById(id);
        byte[] getData = FastDfsApiOpr.download(fileCenter.getFileGroupId(), fileCenter.getFileAddress());
        if (getData == null) {
            j.put("msg", "101");
        } else {
            j.put("msg", "100");
        }
        return j;

    }


    /**
     * 通过id
     * 下载文件
     */
    @GetMapping("/download/{id}")
    public void download(@PathVariable("id") String id, HttpServletResponse response) {
        try {
            FileCenter fileCenter = fileCenterService.selectFileCenterById(id);
            byte[] getData = FastDfsApiOpr.download(fileCenter.getFileGroupId(), fileCenter.getFileAddress());
            response.setContentType("application/octet-stream");
            OutputStream out = response.getOutputStream();
            response.setHeader("Content-Disposition", "attachment; filename=" + java.net.URLEncoder.encode(fileCenter.getFileName(), "UTF-8"));
            out.write(getData);
            out.close();
            FileJournal fileJournal = new FileJournal();
            fileJournal.setFileName(fileCenter.getFileName());
            fileJournal.setFileSize(fileCenter.getFileSize());
            fileJournal.setFileUnit("b");
            fileJournal.setAppId(fileCenter.getAppId());
            fileJournal.setAppName(fileCenter.getAppName());
            fileJournal.setFielPath(fileCenter.getFileAddress());
            fileJournal.setGroupId(fileCenter.getFileGroupId());
            fileJournal.setUdIdentification("下载");
            fileJournal.setUdDate(new Date());
            fileJournalService.insertFileJournal(fileJournal);
        } catch (Exception e) {
            logger.info("文件下载异常" + ExceptionUtil.getExceptionMessage(e));
        }
    }


    /**
     * 获取统计数据
     */
    @GetMapping("/upLoadStatistics")
    public Map<String, Object> upLoadStatistics() {
        Calendar date = Calendar.getInstance();
        Map<String, Object> j = new HashMap<String, Object>();
        String year = String.valueOf(date.get(Calendar.YEAR));
        try {
            Map<String, Object> dataMap = fileCenterService.getUpLoadStatistics(year);
            String[] dataMapArr = new String[dataMap.size()];
            if (dataMap.size() > 0) {
                dataMapArr[0] = dataMap.get("1").toString();
                dataMapArr[1] = dataMap.get("2").toString();
                dataMapArr[2] = dataMap.get("3").toString();
                dataMapArr[3] = dataMap.get("4").toString();
                dataMapArr[4] = dataMap.get("5").toString();
                dataMapArr[5] = dataMap.get("6").toString();
                dataMapArr[6] = dataMap.get("7").toString();
                dataMapArr[7] = dataMap.get("8").toString();
                dataMapArr[8] = dataMap.get("9").toString();
                dataMapArr[9] = dataMap.get("10").toString();
                dataMapArr[10] = dataMap.get("11").toString();
                dataMapArr[11] = dataMap.get("12").toString();
            }
            j.put("dataMapArr", dataMapArr);
        } catch (Exception e) {
            logger.info("[获取统计数据]" + ExceptionUtil.getExceptionMessage(e));
        }
        return j;
    }


    /**
     * 获取文件上传统计数据
     */
    @GetMapping("/getAppData")
    public List<Map<String, Object>> getAppData() {
        List<Map<String, Object>> appDataList = new ArrayList<Map<String, Object>>();

        try {
            appDataList = fileCenterService.getAppDataList();
        } catch (Exception e) {
            logger.info("[获取文件上传统计数据]" + ExceptionUtil.getExceptionMessage(e));
        }
        return appDataList;
    }


    /**
     * 门户上传头像 fqc
     */
    @PostMapping("/uploadPic")
    public AjaxResult uploadPic(@RequestBody String base64, HttpServletRequest hrequest) {
        return this.upLoad(base64Convert(base64), hrequest);
    }







    /**
     * 预览
     * @param id
     * @param response
     * @throws Exception
     */
    @RequestMapping(value = "/preview/{id}")
    public void preview(@PathVariable("id") String id, HttpServletResponse response) throws Exception {
        FileCenter fileCenter = fileCenterService.selectFileCenterById(id);

        response.setContentType("application/pdf");
        // 设置返回文件名
        response.setHeader("Content-Disposition",
                "inline; filename=" + new String((fileCenter.getFileName() + ".pdf").getBytes("UTF8"), "ISO8859_1"));
        try {
            // 从fastdfs中获取实际文件
            byte[] fileByte = FastDfsApiOpr.download(fileCenter.getFileGroupId(), fileCenter.getFileAddress());
            logger.info("输出流====="+fileByte.toString());
            // 输出流
            OutputStream out = response.getOutputStream();
            // 是PDF就直接输出
            if ("pdf".equalsIgnoreCase(fileCenter.getFileType())){
                // 直接输出
                out.write(fileByte);
            }
            // 不是就做转换
            else {
                InputStream byteArrayInputStream = new ByteArrayInputStream(fileByte);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                // 此方法不能多线程使用
                synchronized (officeManager) {
                    try {

                        // 转换文档到pdf
                        long time = System.currentTimeMillis();
                        logger.info("convert start :===========" +  time + "ms");
                        // 转换格式，注意：execute必须要用到，此为转换
                        documentConverter.convert(byteArrayInputStream)
                                .as(typeMap.get(fileCenter.getFileType().toUpperCase()))
                                .to(byteArrayOutputStream)
                                .as(DefaultDocumentFormatRegistry.PDF)
                                .execute();

                        logger.info("convert used :============" +  (System.currentTimeMillis() - time) + "ms");
                        // 输出
                        out.write(byteArrayOutputStream.toByteArray());
                    } catch (OfficeException e) {
                        e.printStackTrace();
                    } finally {

                    }
                }
            }
            out.flush();
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 播放视频时更新视频总时长
     * @param fileId
     * @param videoTime
     */
    @GetMapping("/saveVideoTime")
    public void saveVideoTime(String fileId,long videoTime) {
        fileCenterService.updateVideoTimeById(fileId,videoTime);
    }


    @GetMapping("/getVideoInputStream")
    public void getVideoInputStream(HttpServletRequest request,HttpServletResponse response,String path){
        //获取从那个字节开始读取文件
        String rangeString = request.getHeader("Range");
         //获取响应的输出流
        File file = new File(path);
        OutputStream outputStream = null;
        RandomAccessFile targetFile = null;
        if(file.exists()){
            try{
                outputStream = response.getOutputStream();
                targetFile = new RandomAccessFile(file, "r");
                long fileLength = targetFile.length();
                if(rangeString != null){
                    long range = Long.valueOf(rangeString.substring(rangeString.indexOf("=") + 1, rangeString.indexOf("-")));
                    //设置内容类型
                    response.setHeader("Content-Type", "video/mp4");
                    //设置此次相应返回的数据长度
                    response.setHeader("Content-Length", String.valueOf(fileLength - range));
                    //设置此次相应返回的数据范围
                    response.setHeader("Content-Range", "bytes "+range+"-"+(fileLength-1)+"/"+fileLength);
                    //返回码需要为206，而不是200
                    response.setStatus(HttpServletResponse.SC_PARTIAL_CONTENT);
                    //设定文件读取开始位置（以字节为单位）
                    targetFile.seek(range);

                    byte[] cache = new byte[1024 * 300];
                    int flag;
                    while ((flag = targetFile.read(cache))!=-1){
                        outputStream.write(cache, 0, flag);
                    }
                    outputStream.flush();
                    outputStream.close();
                }
            }catch (IOException e){
                logger.error("文件读取异常",e);
            }finally {
                try{
                    if(outputStream != null){
                        outputStream.close();
                    }

                }catch (IOException e1){
                    logger.error("流关闭异常",e1);
                }
                try{
                    if(targetFile != null){
                        targetFile.close();
                    }
                }catch (IOException e2){
                    logger.error("流关闭异常",e2);
                }
            }

        }
    }



}
