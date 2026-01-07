package com.campus.server.controller;

import com.campus.server.common.result.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/api/check")
    public Result<String> check() {
        return Result.success("服务器运行正常");
    }
}
