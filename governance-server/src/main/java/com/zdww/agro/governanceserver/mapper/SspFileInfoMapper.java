package

        com.zdww.agro.governanceserver.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zdww.agro.governanceserver.entity.SspFileInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 随手拍文件信息表 Mapper 接口
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:09
 */
@Mapper
public interface SspFileInfoMapper extends BaseMapper<SspFileInfo> {

    void save(@Param("file")SspFileInfo sspFileInfo);
}
