package com.example.asm.controller;

import com.example.asm.model.DanhMuc;
import com.example.asm.repository.DanhMucRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/danh-muc")
public class DanhMucController {
    @Autowired
    DanhMucRepository repo;

    // Method to display the list, serves as a reusable fragment provider
    @GetMapping
    public String danhSach(Model model) {
        model.addAttribute("dsDanhMuc", repo.findAll());
        return "danhmuc-list";
    }

    // Method to show the form for adding a new item
    @GetMapping("/them")
    public String formThem(Model model) {
        model.addAttribute("danhMuc", new DanhMuc());
        return "danhmuc-form";
    }

    @GetMapping("/sua/{id}")
    public String formSua(@PathVariable Integer id, Model model) {
        DanhMuc danhMuc = repo.findById(id).orElse(null);

        if (danhMuc == null) {
            // Có thể trả về trang danh sách hoặc redirect
            return "redirect:/danh-muc";
        }

        model.addAttribute("danhMuc", danhMuc);
        return "danhmuc-form";
    }

    // Method to save (create or update) an item and return the updated list
    @PostMapping("/luu")
    public String luu(@ModelAttribute DanhMuc dm, Model model) {
        repo.save(dm);
        // Instead of redirecting, return the updated list fragment directly
        return danhSach(model);
    }

    // Method to delete an item and return the updated list
    @GetMapping("/xoa/{id}")
    public String xoa(@PathVariable Integer id, Model model) {
        repo.deleteById(id);
        // Instead of redirecting, return the updated list fragment directly
        return danhSach(model);
    }
}
