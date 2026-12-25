package com.campus.lostfound.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BorrowItem {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long createUserId;
    private String name;
    private Integer num;
    private String location;
    private String place;
    private String itemDesc;
    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    public BorrowItem() {
    }
}