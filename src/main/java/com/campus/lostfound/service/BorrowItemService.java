package com.campus.lostfound.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.lostfound.entity.BorrowItem;

public interface BorrowItemService {
    Page<BorrowItem> page(int page, int size);
    BorrowItem getById(Long id);
    boolean save(BorrowItem item);
    boolean update(BorrowItem item);
    boolean delete(Long id);
}