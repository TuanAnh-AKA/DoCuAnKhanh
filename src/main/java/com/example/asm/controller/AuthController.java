package com.example.asm.controller;

import com.example.asm.model.BaiDang;
import com.example.asm.model.User;
import com.example.asm.repository.BaiDangRepository;
import com.example.asm.repository.DanhMucRepository;
import com.example.asm.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class AuthController {
    @Autowired
    DanhMucRepository danhMucRepo;
    @Autowired
    BaiDangRepository baiDangRepo;
    @Autowired
    UserRepository userRepository;

    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("user1", new User());
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session) {

        // Kiểm tra user trong DB
        User user = userRepository.findByUsernameAndPassword(username, password);
        if (user != null) {
            // Lưu vào session
            session.setAttribute("user1", user);
            return "redirect:/home";
        } else {
            // Sai thông tin => quay lại login
            return "login";
        }
    }

    @GetMapping("/home")
    public String home(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "minPrice", required = false) Integer minPrice,
            @RequestParam(value = "maxPrice", required = false) Integer maxPrice,
            @RequestParam(value = "categoryId", required = false) Long categoryId,
            @RequestParam(value = "sort", required = false, defaultValue = "asc") String sort,
            @RequestParam(value = "page", defaultValue = "0") int page,
            Model model, HttpSession session
    ) {
        model.addAttribute("danhMucs", danhMucRepo.findAll());

        // Pageable: mỗi trang 9 sản phẩm
        Sort sortBy = sort.equalsIgnoreCase("desc") ?
                Sort.by("gia").descending() :
                Sort.by("gia").ascending();

        Pageable pageable = PageRequest.of(page, 9, sortBy);

        Page<BaiDang> baiDangs = baiDangRepo.filterPosts(keyword, minPrice, maxPrice, categoryId, pageable);

        model.addAttribute("baiDangs", baiDangs.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", baiDangs.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("sort", sort);

        Object user = session.getAttribute("user1");
        model.addAttribute("user1", user);
        return "home";
    }


}
