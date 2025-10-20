package com.lab.framework.task16;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.stereotype.Component;

@Component("toolFactory")
public class ToolFactory implements FactoryBean<Tool> {

    @Override
    public Tool getObject() throws Exception {
        System.out.println("ToolFactory: создается новый экземпляр Tool.");
        return new Tool();
    }

    @Override
    public Class<?> getObjectType() {
        return Tool.class;
    }

    @Override
    public boolean isSingleton() {
        return true;
    }
}