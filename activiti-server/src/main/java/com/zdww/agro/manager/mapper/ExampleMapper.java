package com.zdww.agro.manager.mapper;

import com.zdww.agro.manager.dto.ProcessListDTO;
import com.zdww.agro.manager.vo.ExampleVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月18日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Mapper
public interface ExampleMapper {

    List<ProcessListDTO> getLaunch(ExampleVo exampleVo);

    List<ProcessListDTO> getPending(ExampleVo exampleVo);

    List<ProcessListDTO> getCompleted(ExampleVo exampleVo);
}
