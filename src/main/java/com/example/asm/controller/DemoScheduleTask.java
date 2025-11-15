package com.example.asm.controller;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DemoScheduleTask {
    // Chạy mỗi 5 giây
    @Scheduled(fixedRate = 5000)
    public void hienThiThongBao() {
        System.out.println("🕒 Chương trình đang chạy tự động lúc: " + java.time.LocalTime.now());
    }
}
