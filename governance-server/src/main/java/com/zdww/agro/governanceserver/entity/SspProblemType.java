package

        com.zdww.agro.governanceserver.entity;

    import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

/**
 * 随手拍问题类型表
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
@Data
@ToString
@TableName("ssp_problem_type" )
public class SspProblemType extends Model<SspProblemType> {
private static final long serialVersionUID=1L;

/**
 * 主键id
 */
        @TableId(value = "id")
        private String id;
/**
 * 类型编码
 */
        @TableField("code" )
        private String code;
/**
 * 类型名称
 */
        @TableField("name" )
        private String name;
/**
 * 处理期限(多少天)
 */
        @TableField("time_limit" )
        private Integer timeLimit;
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
 * 数据状态
 */
        @TableField("status" )
        private String status;

}