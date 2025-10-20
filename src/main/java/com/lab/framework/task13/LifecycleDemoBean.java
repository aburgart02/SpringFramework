package com.lab.framework.task13;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class LifecycleDemoBean implements InitializingBean, DisposableBean {

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("LifecycleDemoBean (InitializingBean): Свойства установлены, бин готов.");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("LifecycleDemoBean (DisposableBean): Бин уничтожается.");
    }
}