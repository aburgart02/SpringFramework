package com.lab.framework.task29;

public class XmlConstructorConsumer {
    private final XmlConstructorDependency dependency;

    public XmlConstructorConsumer(XmlConstructorDependency dependency) {
        this.dependency = dependency;
    }

    public void useDependency() {
        System.out.println("Потребитель получил: " + dependency.getInfo());
    }
}