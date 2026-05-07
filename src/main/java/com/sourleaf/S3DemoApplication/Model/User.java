package com.sourleaf.S3DemoApplication.Model;

import com.opencsv.bean.CsvBindByName;


public class User {
    @CsvBindByName(column = "id")
    private int id;
    @CsvBindByName(column = "name")
    private String name;
    @CsvBindByName(column = "call")
    private long call;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getCall() {
        return call;
    }

    public void setCall(long call) {
        this.call = call;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", call=" + call +
                '}';
    }
}
