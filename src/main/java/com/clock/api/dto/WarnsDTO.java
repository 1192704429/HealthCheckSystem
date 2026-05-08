package com.clock.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.clock.api.entity. Warns;
import lombok.Data;
import lombok.ToString;

/**
* @description: 提醒管理数据传输层
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@Data
@ToString
@TableName("warns")
public class WarnsDTO extends Warns {

    /**
     * 姓名
     */
    @TableField(exist = false)
    private String name;
    /**
     * 照片
     */
    @TableField(exist = false)
    private String avatar;
    /**
     * 联系方式
     */
    @TableField(exist = false)
    private String phone;

    /**
     * 联系方式
     */
    @TableField(exist = false)
    private String email;


}
