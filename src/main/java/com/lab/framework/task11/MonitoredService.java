package com.lab.framework.task11;

import org.springframework.stereotype.Service;

@Service
public class MonitoredService {

    public void doWork() throws InterruptedException {
        System.out.println("MonitoredService: выполняю работу...");
        Thread.sleep(500);
    }
}