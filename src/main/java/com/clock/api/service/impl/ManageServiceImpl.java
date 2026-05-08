package com.clock.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.clock.api.dao.ManageDao;
import com.clock.api.dto.ManageDTO;
import com.clock.api.service.ManageService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 管理员业务层实现类
* @author: wuming
* @create: 2025.03.07 13:06:12
*/
@Service("manageService")
public class ManageServiceImpl extends ServiceImpl<ManageDao, ManageDTO> implements ManageService {

    @Override
    public Page<ManageDTO> basePage(ManageDTO manageDTO) {
        if (null != manageDTO.getCurrent() && null != manageDTO.getPageSize())
            manageDTO.setCurrent((manageDTO.getCurrent() - 1) * manageDTO.getPageSize());
        List<ManageDTO> list = this.baseMapper.findList(manageDTO);
        int count = this.baseMapper.findPageCount(manageDTO);
        Page<ManageDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<ManageDTO> findList(ManageDTO manageDTO) {
        return this.baseMapper.findList(manageDTO);
    }

}
