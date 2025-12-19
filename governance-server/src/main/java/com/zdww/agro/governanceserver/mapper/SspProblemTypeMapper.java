package

        com.zdww.agro.governanceserver.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zdww.agro.governanceserver.entity.SspProblemType;
import org.apache.ibatis.annotations.Mapper;

/**
 * 随手拍问题类型表 Mapper 接口
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
@Mapper
public interface SspProblemTypeMapper extends BaseMapper<SspProblemType> {

    String getMaxCode();

}
