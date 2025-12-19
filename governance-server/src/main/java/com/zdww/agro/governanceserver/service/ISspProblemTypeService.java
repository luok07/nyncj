package

        com.zdww.agro.governanceserver.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.governanceserver.entity.SspProblemType;


/**
 * 随手拍问题类型表 服务类
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
public interface ISspProblemTypeService extends IService<SspProblemType> {

    String getMaxCode();

    boolean del(String id);
}