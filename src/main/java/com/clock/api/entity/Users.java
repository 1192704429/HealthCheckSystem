package com.clock.api.entity;

import com.clock.api.common.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 用户管理实体类
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Users extends BaseEntity {

    /**
    * 编号
    */
    private Long id;
    /**
    * 姓名
    */
    private String name;
    /**
    * 照片
    */
    private String avatar;
    /**
    * 年龄
    */
    private Integer age;
    /**
    * 性别
    */
    private Integer sex;
    /**
    * 联系方式
    */
    private String phone;
    /**
    * 家庭住址
    */
    private String address;
    /**
    * 身高
    */
    private Double height;
    /**
    * 体重
    */
    private Double weight;
    /**
    * 登录账号
    */
    private String username;
    /**
    * 登录密码
    */
    private String password;
    /**
    * 邮箱
    */
    private String email;


}
