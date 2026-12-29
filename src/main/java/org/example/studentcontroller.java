package org.example;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.RestController;

@RequestMapping("*/api/student")
@RestController
public class studentcontroller {
    @GetMapping("/text")
    public String text() {
        return "studentapiworking";
    }
}
