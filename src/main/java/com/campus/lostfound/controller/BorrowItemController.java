package com.campus.lostfound.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.lostfound.entity.BorrowItem;
import com.campus.lostfound.entity.SysUser;
import com.campus.lostfound.mapper.SysUserMapper;
import com.campus.lostfound.service.BorrowItemService;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/borrow")
public class BorrowItemController {
    @Resource
    private BorrowItemService service;

    @Resource
    private SysUserMapper sysUserMapper;

    // 工具方法：获取当前登录用户
    private SysUser getLoginUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return sysUserMapper.selectByUsername(username);
    }

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum, Model model) {
        Page<BorrowItem> page = service.page(pageNum, 5);
        model.addAttribute("page", page);
        model.addAttribute("loginUser", getLoginUser());
        return "borrow/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "borrow/add";
    }

    @PostMapping("/save")
    public String save(BorrowItem item) {
        SysUser loginUser = getLoginUser();
        item.setCreateUserId(loginUser.getId());
        service.save(item);
        return "redirect:/borrow/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model, RedirectAttributes ra) {
        SysUser loginUser = getLoginUser();
        BorrowItem item = service.getById(id);
        if (!"ROLE_ADMIN".equals(loginUser.getRole()) && !item.getCreateUserId().equals(loginUser.getId())) {
            ra.addFlashAttribute("msg", "仅可编辑自己发布的借用信息");
            return "redirect:/borrow/list";
        }
        model.addAttribute("item", item);
        model.addAttribute("loginUser", loginUser);
        return "borrow/edit";
    }

    @PostMapping("/update")
    public String update(BorrowItem item, RedirectAttributes ra) {
        SysUser loginUser = getLoginUser();
        BorrowItem dbItem = service.getById(item.getId());
        if (!"ROLE_ADMIN".equals(loginUser.getRole()) && !dbItem.getCreateUserId().equals(loginUser.getId())) {
            ra.addFlashAttribute("msg", "仅可编辑自己发布的借用信息");
            return "redirect:/borrow/list";
        }
        service.update(item);
        return "redirect:/borrow/list";
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("msg", "删除成功");
        return "redirect:/borrow/list";
    }
}