package com.example.microservices.limits_service.controller;

import com.example.microservices.limits_service.bean.Limits;
import com.example.microservices.limits_service.config.LimitsConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Properties;

@RestController
public class LimitsController {

@Autowired
    private LimitsConfiguration configuration;

    @GetMapping("/limits")
    public Limits retrieveLimits() {
        return new Limits(configuration.getMinimum(), configuration.getMaximum());
    }
}
