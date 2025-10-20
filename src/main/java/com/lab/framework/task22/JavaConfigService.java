package com.lab.framework.task22;

public class JavaConfigService {
    private final JavaConfigRepo repo;

    public JavaConfigService(JavaConfigRepo repo) {
        this.repo = repo;
    }

    public void doWork() {
        System.out.println("Сервис получил: " + repo.getData());
    }
}