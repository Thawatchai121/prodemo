package com.example.demo.common.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "student", schema = "public")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // 1. แก้เป็น UUID เพื่อให้ตรงกับชนิดตัวแปร
    @Column(name = "id")
    private UUID id;

    @Column(name = "name")
    private String name;

    @Column(name = "age")
    private Integer age;

    @Column(name = "point")
    private Float point;

    @Column(name = "address")
    private String address;

    // --- Getter และ Setter ชุดใหม่ที่ถูกต้อง ---

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() { // เปลี่ยนชื่อและ type ให้ตรง
        return age;
    }

    public void setAge(Integer age) { // รับค่าเป็น Integer
        this.age = age;
    }

    public Float getPoint() { // เปลี่ยนชื่อและ type ให้ตรง
        return point;
    }

    public void setPoint(Float point) { // รับค่าเป็น Float
        this.point = point;
    }

    public String getAddress() { // เปลี่ยนชื่อให้ตรง
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}