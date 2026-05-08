package com.clock.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.clock.api.entity. Manage;
import lombok.Data;
import lombok.ToString;

/**
* @description: 管理员数据传输层
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@Data
@ToString
@TableName("manage")
public class ManageDTO extends Manage {


}
