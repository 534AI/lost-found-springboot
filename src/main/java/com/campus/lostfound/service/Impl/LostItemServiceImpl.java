package com.campus.lostfound.service.Impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.lostfound.entity.LostItem;
import com.campus.lostfound.mapper.LostItemMapper;
import com.campus.lostfound.service.LostItemService;
import jakarta.annotation.Resource;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class LostItemServiceImpl implements LostItemService {
    @Resource
    private LostItemMapper mapper;

    @Override
    public Page<LostItem> page(int page, int size) {
        return mapper.selectPage(new Page<>(page, size), null);
    }

    @Override
    @Cacheable(value = "lostItem", key = "#id")
    public LostItem getById(Long id) {
        return mapper.selectById(id);
    }

    @Override
    @CacheEvict(value = {"lostItem"}, allEntries = true)
    public boolean save(LostItem item) {
        return mapper.insert(item) > 0;
    }

    @Override
    @CacheEvict(value = {"lostItem"}, allEntries = true)
    public boolean update(LostItem item) {
        return mapper.updateById(item) > 0;
    }

    @Override
    @CacheEvict(value = {"lostItem"}, allEntries = true)
    public boolean delete(Long id) {
        return mapper.deleteById(id) > 0;
    }
}