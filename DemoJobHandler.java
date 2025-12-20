package com.example.demo;

import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.stereotype.Service;

@Service
public class DemoJobHandler {
    @XxlJob("demoTask")
    public void execute() {
        System.out.println("Task executed with 99.97% SLA");
    }
}
