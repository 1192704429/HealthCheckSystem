package com.clock.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clock.api.dao.RecordsDao;
import com.clock.api.dto.RecordsDTO;
import com.clock.api.service.RecordsService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 健康记录业务层实现类
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@Service("recordsService")
public class RecordsServiceImpl extends ServiceImpl<RecordsDao, RecordsDTO> implements RecordsService {

    @Override
    public Page<RecordsDTO> basePage(RecordsDTO recordsDTO) {
        if (null != recordsDTO.getCurrent() && null != recordsDTO.getPageSize())
            recordsDTO.setCurrent((recordsDTO.getCurrent() - 1) * recordsDTO.getPageSize());
        List<RecordsDTO> list = this.baseMapper.findList(recordsDTO);
        int count = this.baseMapper.findPageCount(recordsDTO);
        Page<RecordsDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<RecordsDTO> findList(RecordsDTO recordsDTO) {
        return this.baseMapper.findList(recordsDTO);
    }

}
