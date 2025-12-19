package

        com.zdww.agro.governanceserver.entity;

    import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;
    import lombok.experimental.Accessors;

    import java.util.Date;
    import java.util.List;

/**
 * 随手拍问题表
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
@Data
@ToString
@TableName("ssp_problem" )
@Accessors(chain = true)
public class SspProblem extends Model<SspProblem> {
private static final long serialVersionUID=1L;

/**
 * 主键id
 */
        @TableId(value = "id")
        private String id;
/**
 * 问题类型id
 */
        @TableField("type_id" )
        private String typeId;
/**
 * 问题描述
 */
        @TableField("info" )
        private String info;
/**
 * 地址
 */
        @TableField("address" )
        private String address;
/**
 * 村/社区编码
 */
        @TableField("village_code" )
        private String villageCode;
/**
 * 村/社区名称
 */
        @TableField("village_name" )
        private String villageName;
/**
 * 街道/镇编码
 */
        @TableField("town_code" )
        private String townCode;
/**
 * 街道/镇名称
 */
        @TableField("town_name" )
        private String townName;
/**
 * 区县编码
 */
        @TableField("county_code" )
        private String countyCode;
/**
 * 区县名称
 */
        @TableField("county_name" )
        private String countyName;
/**
 * 自然村
 */
        @TableField("native_village" )
        private String nativeVillage;
/**
 * 当前状态 0问题创建 1农业农村局审核下发 -1 问题审核不通过  2村整改 3镇审核 -3镇审核不通过 4县审核 -4县审核不通过 5农业农村局复核 -5农业农村局审核不通过
 */
        @TableField("state" )
        private String state;
/**
 * 问题来源 1乡镇 2第三方
 */
        @TableField("source" )
        private String source;
/**
 * 整改期限
 */
        @TableField("limit_time" )
            @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss" , timezone = "GMT+8" )
    private Date limitTime;

        @TableField("op_flag" )
        private String opFlag;
/**
 * 创建人
 */
        @TableField("create_by" )
        private String createBy;
/**
 * 创建时间
 */
        @TableField("create_time" )
            @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss" , timezone = "GMT+8" )
    private Date createTime;
/**
 * 更新人
 */
        @TableField("update_by" )
        private String updateBy;
/**
 * 更新时间
 */
        @TableField("update_time" )
            @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss" , timezone = "GMT+8" )
    private Date updateTime;
/**
 * 数据状态 1有效 0无效
 */
        @TableField("status" )
        private String status;

        @TableField("no_pass_reason" )
        private String noPassReason;

        /*提交问题时参数*/
        @TableField(exist = false)
        private String userKey;
        @TableField(exist = false)
        private String fileIds;

        /*回显 问题状态*/
        @TableField(exist = false)
        private String stateName;
        /* 问题的最新整改ID */
        @TableField(exist = false)
        private String currentRectityId;

        @TableField(exist = false)
        private List<SspFileInfo> fileList;
        @TableField(exist = false)
        private String typeName;
}
