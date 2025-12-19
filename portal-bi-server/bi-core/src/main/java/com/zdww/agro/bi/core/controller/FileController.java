package com.zdww.agro.bi.core.controller;


import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.FileType;
import com.zdww.agro.bi.core.entity.FileInfo;
import com.zdww.agro.bi.core.service.FileInfoService;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.FileInfoVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.common.LogAnnotation;
import com.zdww.agro.bi.core.dto.DashboardReleaseDTO;
import com.zdww.agro.bi.core.vo.ResultEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;

@RestController
@Tag(name = "文件管理API")
@RequestMapping(path = "/easysight/biz/v1/file")
public class FileController extends BaseController {

  @Autowired
  private FileInfoService fileInfoService;

  @Operation(summary = "上传文件")
  @Parameter(name = "type", description = "文件类型，可选img|icon|video|audio|file，不传默认file")
  @PostMapping(value = {"/upload/{type}", "/upload"})
  public ResultEntity upload(@RequestBody MultipartFile file, String type) throws BusinessException {
    String originalFilename = file.getOriginalFilename();
    try {
      if (file.getSize() == 0) {
        return returnFail("不能上传空文件");
      }
      validFile(file, type);
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
      byte[] buffer = new byte[1024];
      InputStream inputStream = file.getInputStream();
      int len;
      while ((len = inputStream.read(buffer)) > -1) {
        baos.write(buffer, 0, len);
      }
      baos.flush();
      FileInfo fileInfo = fileInfoService.store(baos.toByteArray(), file.getSize(),
          file.getContentType(), originalFilename);
      return returnSuccess(BeanUtils.copy(fileInfo, FileInfoVO.class));
    } catch (IOException e) {
      return returnFail(e.getMessage());
    }
  }

  /**
   * 校验文件
   *
   * @throws BusinessException
   */
  private void validFile(MultipartFile file, String type) throws BusinessException {
    long size = file.getSize();
    switch (FileType.getType(type)) {
      case IMG:
        validFileType(file, "上传图片类型不支持，必须为PNG/JPEG/GIF格式", MediaType.IMAGE_PNG_VALUE,
            MediaType.IMAGE_JPEG_VALUE, MediaType.IMAGE_GIF_VALUE);
        if (size < FileType.IMG.getMin() || size > FileType.IMG.getMax()) {
          throw new BusinessException("上传图片必须在1KB至2MB之间");
        }
        break;
      case DASHBOARD:
        if (size < FileType.DASHBOARD.getMin() || size > FileType.DASHBOARD.getMax()) {
          throw new BusinessException("上传大屏图片必须在200KB至4MB之间");
        }
        validDashBoardImg(file);
        break;
      case ICON:
        validFileType(file, "上传图片类型不支持，必须为PNG/JPEG/GIF格式", MediaType.IMAGE_PNG_VALUE,
            MediaType.IMAGE_JPEG_VALUE, MediaType.IMAGE_GIF_VALUE);
        if (size < FileType.ICON.getMin() || size > FileType.ICON.getMax()) {
          throw new BusinessException("上传图标必须在0KB至2MB之间");
        }
        break;
      case VIDEO:
        if (size < FileType.VIDEO.getMin() || size > FileType.VIDEO.getMax()) {
          throw new BusinessException("上传图片必须在1KB至100MB之间");
        }
        break;
      case AUDIO:
        if (size < FileType.AUDIO.getMin() || size > FileType.AUDIO.getMax()) {
          throw new BusinessException("上传图片必须在1KB至100MB之间");
        }
        break;
      default:
        if (size < FileType.FILE.getMin() || size > FileType.FILE.getMax()) {
          throw new BusinessException("上传文件必须在0KB至100MB之间");
        }
    }
  }

  /**
   * 校验文件类型
   *
   * @param file         文件
   * @param errMsg       错误提醒
   * @param supportTypes 支持的类型，为空表示都支持
   * @throws BusinessException
   */
  private void validFileType(MultipartFile file, String errMsg, String... supportTypes)
      throws BusinessException {
    if (file.getContentType() == null) {
      throw new BusinessException("上传文件类型无法识别");
    }
    if (supportTypes == null || supportTypes.length == 0) {
      return;
    }
    if (!Arrays.asList(supportTypes).contains(file.getContentType())) {
      throw new BusinessException(errMsg);
    }
  }

  /**
   * 校验仪表盘大屏图片
   *
   * @throws BusinessException
   */
  private void validDashBoardImg(MultipartFile file) throws BusinessException {
    validFileType(file, "上传大屏图片类型不支持，必须为PNG/JPEG格式", MediaType.IMAGE_PNG_VALUE,
        MediaType.IMAGE_JPEG_VALUE);
    try {
      double maxRat = 2;
      double minRat = 0.5;
      BufferedImage image = ImageIO.read(file.getInputStream());
      BigDecimal rat = new BigDecimal(image.getWidth()).divide(new BigDecimal(image.getHeight()),
          RoundingMode.FLOOR);
      if (rat.compareTo(BigDecimal.valueOf(minRat)) < 0
          || rat.compareTo(BigDecimal.valueOf(maxRat)) > 0) {
        throw new BusinessException("宽高比例不合适，宽高比例不能超出2倍");
      }
    } catch (IOException e) {
      throw new BusinessException(e.getMessage());
    }
  }

  @Operation(summary = " 获取文件")
  @GetMapping("/fetch/{key:.+}")
  public Resource fetch(@PathVariable String key) throws BusinessException {
    FileInfo fileInfo = fileInfoService.findByKey(key);
    if (key == null) {
      throw new BusinessException("文件未找到");
//      return returnFail404("文件未找到");
    }
    return new ByteArrayResource(fileInfo.getFile());
//    return returnSuccess(file);
  }

  @LogAnnotation(appName = Consts.APP_NAME, moduleName = "文件管理", operation = "下载文件")
  @Operation(summary = "下载文件")
  @GetMapping("/download/{key:.+}")
  public Resource download(@PathVariable String key) throws BusinessException {
    FileInfo fileInfo = fileInfoService.findByKey(key);
    if (key == null) {
//      return returnFail404("文件未找到");
      throw new BusinessException("文件未找到");
    }
    return new ByteArrayResource(fileInfo.getFile());
//    return returnSuccess(file);
  }
}
