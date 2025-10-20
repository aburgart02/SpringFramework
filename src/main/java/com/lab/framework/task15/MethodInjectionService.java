package com.lab.framework.task15;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MethodInjectionService {

    private DependencyForMethod dependency;

    @Autowired
    public void injectDependency(DependencyForMethod dependency) {
        System.out.println("MethodInjectionService: Зависимость внедрена через метод injectDependency().");
        this.dependency = dependency;
    }

    public void useInjectedDependency() {
        if (dependency != null) {
            System.out.println(dependency.getMessage());
        } else {
            System.out.println("Зависимость не была внедрена.");
        }
    }
}