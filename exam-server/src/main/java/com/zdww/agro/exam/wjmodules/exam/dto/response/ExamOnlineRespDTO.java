package com.zdww.agro.exam.wjmodules.exam.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zdww.agro.exam.wjmodules.exam.dto.ExamDTO;
import com.zdww.agro.exam.wjmodules.paper.enums.ExamState;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
* <p>
* 考试分页响应类
* </p>
*
* @author lsp
* @since 2020-07-25 16:18
*/
@Data
@ApiModel(value="在线考试分页响应类", description="在线考试分页响应类")
public class ExamOnlineRespDTO extends ExamDTO {

    private static final long serialVersionUID = 1L;



    public Integer getState(){
        if(ExamState.DISABLED.equals(super.getState())){
            return super.getState();
        }

        if(super.getTimeLimit()!=null && super.getTimeLimit()){

            if(System.currentTimeMillis() < super.getStartTime().getTime() ){
                return ExamState.READY_START;
            }

            if(System.currentTimeMillis() > super.getEndTime().getTime()){
                return ExamState.OVERDUE;
            }

            if(System.currentTimeMillis() > super.getStartTime().getTime()
                    && System.currentTimeMillis() < super.getEndTime().getTime()
                    && !ExamState.DISABLED.equals(super.getState())){
                return ExamState.ENABLE;
            }

        }

        return super.getState();
    }

}
