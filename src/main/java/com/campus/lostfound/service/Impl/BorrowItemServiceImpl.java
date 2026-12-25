package com.campus.lostfound.service.Impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.lostfound.entity.BorrowItem;
import com.campus.lostfound.mapper.BorrowItemMapper;
import com.campus.lostfound.service.BorrowItemService;
import jakarta.annotation.Resource;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class BorrowItemServiceImpl implements BorrowItemService {
    @Resource
    private BorrowItemMapper mapper;

    @Override
    public Page<BorrowItem> page(int page, int size) {
        return mapper.selectPage(new Page<>(page, size), null);
    }

    @Override
    @Cacheable(value = "borrowItem", key = "#id")
    public BorrowItem getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    @CacheEvict(value = {"borrowItem"}, allEntries = true)
    public boolean save(BorrowItem item) {
        // 行数>0返回true
        return mapper.insert(item) > 0;
    }

    @Override
    @CacheEvict(value = {"borrowItem"}, allEntries = true)
    public boolean update(BorrowItem item) {
        return mapper.updateById(item) > 0;
    }

    @Override
    @CacheEvict(value = {"borrowItem"}, allEntries = true)
    public boolean delete(Long id) {
        return mapper.deleteById(id) > 0;
    }
}