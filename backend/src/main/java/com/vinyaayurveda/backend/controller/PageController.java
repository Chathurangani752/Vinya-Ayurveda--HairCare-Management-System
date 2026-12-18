package com.vinyaayurveda.backend.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    @GetMapping({"/profile"})
    public String profile() { return "profile"; }

    @GetMapping("/progress")
    public String progress() { return "progress"; }
}
