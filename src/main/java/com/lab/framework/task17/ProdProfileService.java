package com.lab.framework.task17;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class ProdProfileService implements ProfiledService {
    @Override
    public String getProfileInfo() {
        return "Активен продуктовый профиль (PROD).";
    }
}