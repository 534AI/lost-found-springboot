package com.campus.lostfound.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.lostfound.entity.LostItem;
import com.campus.lostfound.entity.SysUser;
import com.campus.lostfound.mapper.SysUserMapper;
import com.campus.lostfound.service.LostItemService;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/lost")
public class LostItemController {
    @Resource
    private LostItemService service;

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
        Page<LostItem> page = service.page(pageNum, 5);
        model.addAttribute("page", page);
        model.addAttribute("loginUser", getLoginUser());
        return "lost/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "lost/add";
    }

    @PostMapping("/save")
    public String save(LostItem item) {
        SysUser loginUser = getLoginUser();
        item.setCreateUserId(loginUser.getId());
        service.save(item);
        return "redirect:/lost/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model, RedirectAttributes ra) {
        SysUser loginUser = getLoginUser();
        LostItem item = service.getById(id);
        if (!"ROLE_ADMIN".equals(loginUser.getRole()) && !item.getCreateUserId().equals(loginUser.getId())) {
            ra.addFlashAttribute("msg", "仅可编辑自己发布的失物信息");
            return "redirect:/lost/list";
        }
        model.addAttribute("item", item);
        model.addAttribute("loginUser", loginUser);
        return "lost/edit";
    }

    @PostMapping("/update")
    public String update(LostItem item, RedirectAttributes ra) {
        SysUser loginUser = getLoginUser();
        LostItem dbItem = service.getById(item.getId());
        if (!"ROLE_ADMIN".equals(loginUser.getRole()) && !dbItem.getCreateUserId().equals(loginUser.getId())) {
            ra.addFlashAttribute("msg", "仅可编辑自己发布的失物信息");
            return "redirect:/lost/list";
        }
        service.update(item);
        return "redirect:/lost/list";
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("msg", "删除成功");
        return "redirect:/lost/list";
    }
}