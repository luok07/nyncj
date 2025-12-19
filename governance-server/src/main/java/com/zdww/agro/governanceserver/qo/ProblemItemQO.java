package com.zdww.agro.governanceserver.qo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;


@Data
@ToString
@TableName("ssp_problem" )
@Accessors(chain = true)
public class ProblemItemQO {

    /**
     * 地址
     */
    private String address;

    /**
     * 问题类型id
     */
    private String typeId;
    /**
     * 问题描述
     */
    private String info;

    /*
    * 问题相关文件ID
    * */
    private String fileIds;


}
