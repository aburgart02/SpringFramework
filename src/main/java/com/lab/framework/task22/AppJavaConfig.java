package com.lab.framework.task22;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppJavaConfig {

    @Bean
    public JavaConfigRepo javaConfigRepo() {
        return new JavaConfigRepo();
    }

    @Bean
    public JavaConfigService javaConfigService() {
        return new JavaConfigService(javaConfigRepo());
    }
}