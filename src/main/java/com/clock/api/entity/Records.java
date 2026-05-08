package com.clock.api.entity;

import com.clock.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 健康记录实体类
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Records extends BaseEntity {

    /**
    * 记录编号
    */
    private Long id;
    /**
    * 所属用户
    */
    private Long userId;
    /**
    * 体温
    */
    private Double temperature;
    /**
    * 身体状况
    */
    private String info;
    /**
    * 是否接触风险人员
    */
    private Integer danger;
    /**
    * 健康码截图
    */
    private String img;
    /**
    * 打卡时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 记录日期
    */
    private String dayTime;


}
