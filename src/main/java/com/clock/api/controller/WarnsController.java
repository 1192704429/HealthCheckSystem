package com.clock.api.controller;

import com.clock.api.common.BaseController;
import com.clock.api.common.ReturnMsg;
import com.clock.api.dto.WarnsDTO;
import com.clock.api.service.WarnsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.clock.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;
import java.util.Date;
/**
* @description: 提醒管理对外接口层
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@RestController
@RequestMapping("/warns")
public class WarnsController extends BaseController<WarnsService, WarnsDTO> {


    @Override
    @Resource(name = "warnsService")
    protected void setBaseService(WarnsService warnsService) {
        this.baseService = warnsService;
    }

    /**
    * 默认分页查询
    * @param warnsDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody WarnsDTO warnsDTO) {
        return ReturnMsg.ok(baseService.basePage(warnsDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param warnsDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody WarnsDTO warnsDTO) {
        return ReturnMsg.ok(baseService.findList(warnsDTO));
    }

    @Override
    protected void beforeSave(WarnsDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

