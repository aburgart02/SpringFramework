package com.lab.framework.task18;

public class XmlReportGenerator {
    private XmlReportDataSource dataSource;

    public void setDataSource(XmlReportDataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void generate() {
        System.out.println(dataSource.getData());
    }
}