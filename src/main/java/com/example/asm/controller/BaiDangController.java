package com.example.asm.controller;

import com.example.asm.model.BaiDang;
import com.example.asm.model.DanhMuc;
import com.example.asm.repository.BaiDangRepository;
import com.example.asm.repository.DanhMucRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/bai-dang")
public class BaiDangController {
    @Autowired
    BaiDangRepository repo;
    @Autowired
    DanhMucRepository danhMucRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("dsBaiDang", repo.findAll());
        model.addAttribute("baiDang", new BaiDang());
        model.addAttribute("dsDanhMuc", danhMucRepository.findAll()); // lấy danh mục
        return "bai-dang";
    }

    @PostMapping("/luu")
    public String luu(@ModelAttribute BaiDang baiDang) {
        // Lấy id danh mục từ form
        Integer dmId = baiDang.getDanhMuc().getId();

        // Tìm đối tượng DanhMuc thật trong repo
        Optional<DanhMuc> dm = danhMucRepository.findById(dmId);
        if (dm != null) {
            baiDang.setDanhMuc(dm.get()); // gắn lại object đầy đủ
        }


        repo.save(baiDang);
        return "redirect:/bai-dang";
    }


    @GetMapping("/xoa/{id}")
    public String xoa(@PathVariable Integer id) {
        repo.deleteById(id);
        return "redirect:/bai-dang";
    }

    @GetMapping("/sua/{id}")
    public String sua(@PathVariable Integer id, Model model) {
        Optional<BaiDang> bd = repo.findById(id);
        if (bd == null) {
            return "redirect:/bai-dang"; // Nếu không tìm thấy thì quay lại danh sách
        }
        model.addAttribute("dsBaiDang", repo.findAll());
        model.addAttribute("baiDang", bd); // Nạp bài đăng cũ vào form
        model.addAttribute("dsDanhMuc", danhMucRepository.findAll()); // lấy danh mục
        return "bai-dang";
    }
}
