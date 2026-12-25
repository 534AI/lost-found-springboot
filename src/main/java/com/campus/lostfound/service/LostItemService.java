package com.campus.lostfound.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.lostfound.entity.LostItem;

public interface LostItemService {
    Page<LostItem> page(int page, int size);
    LostItem getById(Long id);
    boolean save(LostItem item);
    boolean update(LostItem item);
    boolean delete(Long id);
}