package com.clock.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.clock.api.entity. Records;
import lombok.Data;
import lombok.ToString;

/**
* @description: 健康记录数据传输层
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@Data
@ToString
@TableName("records")
public class RecordsDTO extends Records {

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

}
