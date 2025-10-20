package com.lab.framework.task8;

public class XmlConfiguredUserService {
    private final XmlConfiguredUserRepository repository;

    public XmlConfiguredUserService(XmlConfiguredUserRepository repository) {
        this.repository = repository;
    }

    public void showUser() {
        System.out.println("Found: " + repository.findUser());
    }
}