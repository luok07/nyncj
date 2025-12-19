package

        com.zdww.agro.governanceserver.entity;

    import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

/**
 * 随手拍文件信息表
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:09
 */
@Data
@ToString
@TableName("ssp_file_info" )
public class SspFileInfo extends Model<SspFileInfo> {
private static final long serialVersionUID=1L;

/**
 * 文件ID
 */
        @TableId(value = "id")
        private String id;
/**
 * 文件名称
 */
        @TableField("file_name" )
        private String fileName;
/**
 * 文件后缀
 */
        @TableField("file_mine" )
        private String fileMine;
/**
 * 文件大小
 */
        @TableField("file_size" )
        private String fileSize;
/**
 * 文件地址
 */
        @TableField("file_url" )
        private String fileUrl;
/**
 * 业务ID
 */
        @TableField("biz_id" )
        private String bizId;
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
 * 数据有效性;1有效 0无效
 */
        @TableField("status" )
        private String status;

        /**
         * 区分 视频 图片类型
         */
        @TableField("type" )
        private String type;

}