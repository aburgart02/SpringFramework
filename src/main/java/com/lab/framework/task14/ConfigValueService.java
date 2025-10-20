package com.lab.framework.task14;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ConfigValueService {

    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String appVersion;

    public void printConfigValues() {
        System.out.println("App Name from properties: " + appName);
        System.out.println("App Version from properties: " + appVersion);
    }
}