package com.zdww.agro.governanceserver.qo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.Date;
import java.util.List;

@Data
@ToString
@TableName("ssp_problem" )
@Accessors(chain = true)
public class ProblemSubmitQO {

    /**
     * 村/社区编码
     */
    private String villageCode;
    /**
     * 村/社区名称
     */
    private String villageName;
    /**
     * 街道/镇编码
     */
    private String townCode;
    /**
     * 街道/镇名称
     */
    private String townName;
    /**
     * 区县编码
     */
    private String countyCode;
    /**
     * 区县名称
     */
    private String countyName;
    /**
     * 自然村
     */
    private String nativeVillage;

    /*
    * 用户KEY
    * */
    private String userKey;


    /**
     * 问题列表
     */
    private List<ProblemItemQO> problemList;

}
