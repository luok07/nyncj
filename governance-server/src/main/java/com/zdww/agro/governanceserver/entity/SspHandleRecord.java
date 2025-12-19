package

        com.zdww.agro.governanceserver.entity;

    import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;
    import lombok.experimental.Accessors;

    import java.util.Date;

/**
 * 随手拍流程记录表
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
@Data
@ToString
@TableName("ssp_handle_record" )
@Accessors(chain = true)
public class SspHandleRecord extends Model<SspHandleRecord> {
private static final long serialVersionUID=1L;

/**
 * 主键id
 */
        @TableId(value = "id")
        private String id;
/**
 * 问题id
 */
        @TableField("problem_id" )
        private String problemId;
/**
 * 整改id
 */
        @TableField("rectity_id" )
        private String rectityId;
/**
 * 处理操作对应problem表state  0问题创建 1农业农村局审核下发 -1 问题审核不通过  2村整改 3镇审核 -3镇审核不通过 4县审核 -4县审核不通过 5农业农村局复核 -5农业农村局审核不通过
 */
        @TableField("handle_type" )
        private String handleType;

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
 * 数据状态 0历史节点 1当前节点
 */
        @TableField("status" )
        private String status;

}