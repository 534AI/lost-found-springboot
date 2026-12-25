package com.campus.lostfound.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LostItem {
    private Long createUserId; // 发布者用户id
    @TableId(type = IdType.AUTO)
    private Long id;
    private String itemName;
    private String itemDesc;
    private String place;
    private LocalDateTime lostTime;
    private String contact;
    private Integer status;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    public LostItem() {
    }
}