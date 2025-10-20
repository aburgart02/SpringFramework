package com.lab.framework.task17;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevProfileService implements ProfiledService {
    @Override
    public String getProfileInfo() {
        return "Активен профиль разработки (DEV).";
    }
}