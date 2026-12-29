package com.brocade.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Random;

@RestController
@RequestMapping("/api") // 【关键】强行指定基础路径
public class ZhuangBrocadeController {

    private static final String[] IMAGES = {
            "/images/zhuang1.jpg", "/images/zhuang2.jpg", "/images/zhuang3.jpg",
            "/images/zhuang4.jpg", "/images/zhuang5.jpg", "/images/zhuang6.jpg", "/images/zhuang7.jpg"
    };

    @GetMapping("/random-pattern") // 【关键】完整路径就是 /api/random-pattern
    public String getRandomPattern() {
        Random random = new Random();
        return IMAGES[random.nextInt(IMAGES.length)];
    }
}