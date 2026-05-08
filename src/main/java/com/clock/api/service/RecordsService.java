package com.clock.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.clock.api.dto.RecordsDTO;
import java.util.List;
/**
* @description: 健康记录业务层接口
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
public interface RecordsService extends IService<RecordsDTO> {

    /**
    * 默认分页方法
    * @param recordsDTO
    * @return
    */
    Page<RecordsDTO> basePage(RecordsDTO recordsDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param recordsDTO
    * @return
    */
    List<RecordsDTO> findList(RecordsDTO recordsDTO);

}
