package com.clock.api.entity;

import com.clock.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 提醒管理实体类
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Warns extends BaseEntity {

    /**
    * 编号
    */
    private Long id;
    /**
    * 所属用户
    */
    private Long userId;
    /**
    * 闹钟时间
    */
    private String logTime;
    /**
    * 状态
    */
    private Integer status;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
