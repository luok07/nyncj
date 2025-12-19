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
 * 随手拍整改表
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
@Data
@ToString
@TableName("ssp_rectity" )
@Accessors(chain = true)
public class SspRectity extends Model<SspRectity> {
private static final long serialVersionUID=1L;

/**
 * 主键id
 */
        @TableId(value = "id")
        private String id;
/**
 * 问题类型
 */
        @TableField("problem_id" )
        private String problemId;
/**
 * 是否当前整改数据 0否 1是
 */
        @TableField("current_state" )
        private String currentState;
/**
 * 整改措施
 */
        @TableField("measure" )
        private String measure;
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


    @TableField(exist = false)
    private List<SspFileInfo> fileList;
}