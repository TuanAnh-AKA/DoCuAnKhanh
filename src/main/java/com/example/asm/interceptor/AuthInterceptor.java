package com.example.asm.interceptor;

import org.springframework.stereotype.Component;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        String uri = request.getRequestURI();
        System.out.println("⚙️ Interceptor kiểm tra URI: " + uri);


        if (uri.startsWith("/login") ||
                uri.startsWith("/logout") ||
                uri.startsWith("/error") ||
                uri.startsWith("/css") ||
                uri.startsWith("/js") ||
                uri.startsWith("/images")) {
            return true;
        }

        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user1") != null) {
            return true; // Đã đăng nhập
        }

        // Nếu chưa đăng nhập → chuyển hướng đến trang login
        response.sendRedirect("/login");
        return false;
    }
}
