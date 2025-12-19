package

        com.zdww.agro.governanceserver.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.governanceserver.entity.SspRectity;
import com.zdww.agro.governanceserver.qo.ProblemRectQO;


/**
 * 随手拍整改表 服务类
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
public interface ISspRectityService extends IService<SspRectity> {

    String rectProblem(ProblemRectQO problemRectQO);


    String cityRectProblem(ProblemRectQO problemRectQO);

    SspRectity getCurrentRectity(String problemId);
}
