package com.example.demo.common.dto;
import java.util.UUID;

public class StudentRes {

    private UUID id;
    private String name;
    private Integer age;
    private Float point;
    private String address;


    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Float getPoint() { return point; }
    public void setPoint(Float point) { this.point = point; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}