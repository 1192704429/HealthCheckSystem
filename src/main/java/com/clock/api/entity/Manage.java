package com.clock.api.entity;

import com.clock.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 管理员实体类
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Manage extends BaseEntity {

    /**
    * 编号
    */
    private Long id;
    /**
    * 用户名
    */
    private String username;
    /**
    * 密码
    */
    private String password;
    /**
    * 头像
    */
    private String headImg;
    /**
    * 昵称
    */
    private String nickname;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
