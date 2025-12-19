package

        com.zdww.agro.governanceserver.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.governanceserver.entity.SspFileInfo;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.List;


/**
 * 随手拍文件信息表 服务类
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:09
 */
public interface ISspFileInfoService extends IService<SspFileInfo> {

    List<SspFileInfo> upload(List<MultipartFile> files, HttpServletRequest request);

    List<SspFileInfo> listByBizId(String bizId);

    void deleteFile(String fileId);
}