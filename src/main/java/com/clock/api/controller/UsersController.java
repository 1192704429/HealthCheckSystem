package com.clock.api.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.clock.api.common.BaseController;
import com.clock.api.common.ReturnMsg;
import com.clock.api.dto.UsersDTO;
import com.clock.api.service.UsersService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

import com.clock.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;

/**
 * @description: 用户管理对外接口层
 * @author: wuming
 * @create: 2025.03.07 13:06:12
 */
@RestController
@RequestMapping("/users")
public class UsersController extends BaseController<UsersService, UsersDTO> {


    @Override
    @Resource(name = "usersService")
    protected void setBaseService(UsersService usersService) {
        this.baseService = usersService;
    }

    /**
     * 默认分页查询
     *
     * @param usersDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody UsersDTO usersDTO) {
        return ReturnMsg.ok(baseService.basePage(usersDTO));
    }

    /**
     * 根据XML中的sql语句进行查询
     *
     * @param usersDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody UsersDTO usersDTO) {
        return ReturnMsg.ok(baseService.findList(usersDTO));
    }


    @PostMapping(value = "/updatePwdByEmail")
    public ReturnMsg updatePwdByEmail(@RequestBody UsersDTO usersDTO) {
        LambdaQueryWrapper<UsersDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UsersDTO::getEmail, usersDTO.getEmail()).last("limit 1");
        UsersDTO baseServiceOne = this.baseService.getOne(queryWrapper);
        if (null == baseServiceOne) return ReturnMsg.ok();
        usersDTO.setId(baseServiceOne.getId());
        this.baseService.updateById(usersDTO);
        return ReturnMsg.ok();
    }

}

