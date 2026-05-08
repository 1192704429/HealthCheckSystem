package com.clock.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clock.api.dao.WarnsDao;
import com.clock.api.dto.WarnsDTO;
import com.clock.api.service.WarnsService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 提醒管理业务层实现类
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@Service("warnsService")
public class WarnsServiceImpl extends ServiceImpl<WarnsDao, WarnsDTO> implements WarnsService {

    @Override
    public Page<WarnsDTO> basePage(WarnsDTO warnsDTO) {
        if (null != warnsDTO.getCurrent() && null != warnsDTO.getPageSize())
            warnsDTO.setCurrent((warnsDTO.getCurrent() - 1) * warnsDTO.getPageSize());
        List<WarnsDTO> list = this.baseMapper.findList(warnsDTO);
        int count = this.baseMapper.findPageCount(warnsDTO);
        Page<WarnsDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<WarnsDTO> findList(WarnsDTO warnsDTO) {
        return this.baseMapper.findList(warnsDTO);
    }

}
