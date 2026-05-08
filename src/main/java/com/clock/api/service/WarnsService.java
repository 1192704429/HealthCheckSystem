package com.clock.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.clock.api.dto.WarnsDTO;
import java.util.List;
/**
* @description: 提醒管理业务层接口
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
public interface WarnsService extends IService<WarnsDTO> {

    /**
    * 默认分页方法
    * @param warnsDTO
    * @return
    */
    Page<WarnsDTO> basePage(WarnsDTO warnsDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param warnsDTO
    * @return
    */
    List<WarnsDTO> findList(WarnsDTO warnsDTO);

}
