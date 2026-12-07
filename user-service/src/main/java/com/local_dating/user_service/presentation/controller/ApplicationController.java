package com.local_dating.user_service.presentation.controller;

import com.local_dating.user_service.presentation.dto.ApplicationInfoDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** 인증 없이 확인할 수 있는 서비스 기본 정보 엔드포인트. */
@RestController
public class ApplicationController {
    @Value("${spring.application.name}")
    private String applicationName;

    @GetMapping("/")
    public ApplicationInfoDto info() {
        return new ApplicationInfoDto(applicationName, "/actuator/health");
    }

}
