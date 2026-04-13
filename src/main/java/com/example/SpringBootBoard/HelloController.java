package com.example.SpringBootBoard;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
        @RestController
        public class HelloController {

        @GetMapping("/")
        public String hello() {
            return "hello 스프링 시작";
        }
    }

