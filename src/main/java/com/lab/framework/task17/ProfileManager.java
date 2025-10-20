package com.lab.framework.task17;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProfileManager {
    private final ProfiledService profiledService;

    @Autowired
    public ProfileManager(ProfiledService profiledService) {
        this.profiledService = profiledService;
    }

    public void printActiveProfile() {
        System.out.println(profiledService.getProfileInfo());
    }
}