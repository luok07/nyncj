package com.zdww.agro.manager.mapper;

import com.zdww.agro.manager.dto.DynamicFormDTO;
import com.zdww.agro.manager.vo.FormMapVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月21日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Mapper
public interface TaskExMapper {

    void setDynamicForm(DynamicFormDTO dynamicFormDTO);

    DynamicFormDTO getDynamicForm(@Param("id") Integer id);

    List<FormMapVo> getDynamicFormByResourceId(String resourceId);
    
    List<DynamicFormDTO> getDynamicForms(List<Integer> list);

    void updateDynamicForm(DynamicFormDTO dynamicFormDTO);

    void removeDynamicForm(Integer id);

    DynamicFormDTO getParam(String taskId);

}
