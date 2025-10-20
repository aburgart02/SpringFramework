package com.lab.framework.task28;

public class XmlBeanWithPayload {
    private final String name;
    private final int year;

    public XmlBeanWithPayload(String name, int year) {
        this.name = name;
        this.year = year;
    }

    public void display() {
        System.out.println("Бин, созданный с параметрами: Name=" + name + ", Year=" + year);
    }
}