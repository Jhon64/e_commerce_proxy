package com.jhon64.gateway_proxy.controller.v1;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController(value = "/v1/home")
public class HomeController {

    @GetMapping("/init")
    public String home() {
        return "Welcome to Gateway Proxy!";
    }
}
