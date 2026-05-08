package com.clock.api.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.clock.api.common.BaseController;
import com.clock.api.common.ReturnMsg;
import com.clock.api.common.util.LocalDateTimeUtils;
import com.clock.api.dto.RecordsDTO;
import com.clock.api.service.RecordsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.clock.api.common.BaseSelectEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;

import com.clock.api.service.UsersService;
import com.clock.api.dto.UsersDTO;

import javax.annotation.Resource;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

import com.clock.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;

import java.util.Date;

/**
 * @description: 健康记录对外接口层
 * @author: wuming
 * @create: 2025.03.07 13:06:12
 */
@RestController
@RequestMapping("/records")
public class RecordsController extends BaseController<RecordsService, RecordsDTO> {

    @Autowired
    private UsersService usersService;

    @Override
    @Resource(name = "recordsService")
    protected void setBaseService(RecordsService recordsService) {
        this.baseService = recordsService;
    }

    /**
     * 默认分页查询
     *
     * @param recordsDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody RecordsDTO recordsDTO) {
        return ReturnMsg.ok(baseService.basePage(recordsDTO));
    }

    /**
     * 根据XML中的sql语句进行查询
     *
     * @param recordsDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody RecordsDTO recordsDTO) {
        return ReturnMsg.ok(baseService.findList(recordsDTO));
    }

    @Override
    protected void beforeSave(RecordsDTO entity) throws Exception {
        String time = LocalDateTimeUtils.formatTime(LocalDateTime.now(), LocalDateTimeUtils.yyyy_MM_dd);
        LambdaQueryWrapper<RecordsDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(RecordsDTO::getDayTime, time).eq(RecordsDTO::getUserId, entity.getUserId());
        int count = this.baseService.count(queryWrapper);
        if (count > 0) {
            throw new Exception("用户今日健康数据已存在~");
        }
        entity.setDayTime(time);
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    @GetMapping("/all/users")
    public ReturnMsg allUsers() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<UsersDTO> dtos = usersService.list();
        for (UsersDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

}

