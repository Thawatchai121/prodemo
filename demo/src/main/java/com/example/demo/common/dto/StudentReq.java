package com.example.demo.common.dto;

import java.util.UUID; // ต้อง import UUID ด้วยครับ

public class StudentReq {

    private UUID id;

    private String name;

    private Integer age;

    private Float point;

    private String address;


    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getAge() {
        return age;
    }

    public void setPoint(Float point) {
        this.point = point;
    }

    public Float getPoint() {
        return point;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
}