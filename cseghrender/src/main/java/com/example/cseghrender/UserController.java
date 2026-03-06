package com.example.cseghrender;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/demo")
    public String demo() {
        return "I am good, how are you?";
    }

}