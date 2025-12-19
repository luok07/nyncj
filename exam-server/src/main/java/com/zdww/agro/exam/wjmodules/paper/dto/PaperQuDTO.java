package com.zdww.agro.exam.wjmodules.paper.dto;

import com.zdww.agro.exam.wjmodules.qu.entity.QuAnswer;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
* <p>
* 试卷考题请求类
* </p>
*
* @author lsp
* @since 2022-09-30 17:31
*/
@Data
@ApiModel(value="试卷考题", description="试卷考题")
public class PaperQuDTO implements Serializable {

    private static final long serialVersionUID = 1L;


    @ApiModelProperty(value = "ID", required=true)
    private String id;

    @ApiModelProperty(value = "试卷ID", required=true)
    private String paperId;

    @ApiModelProperty(value = "题目ID", required=true)
    private String quId;

    @ApiModelProperty(value = "题目内容", required=true)
    private String quContent;

    @ApiModelProperty(value = "填空空数", required=true)
    private Integer quBlankFillCount;

    @ApiModelProperty(value = "题目类型", required=true)
    private Integer quType;

    @ApiModelProperty(value = "问题排序", required=true)
    private Integer sort;

    @ApiModelProperty(value = "是否已答", required=true)
    private Boolean answered;

    @ApiModelProperty(value = "选项ids", required=true)
    private String quIds;

    @ApiModelProperty(value = "选项names", required=true)
    private String quNames;

    @ApiModelProperty(value = "已选项ids", required=true)
    private String answerIds;

    @ApiModelProperty(value = "已选项Names", required=true)
    private String answerNames;

    //private List<String> quIdList;
    //private List<String> quNameList;

    private List<QuAnswer> quAnswerList;

}
