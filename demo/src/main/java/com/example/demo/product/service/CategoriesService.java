package com.example.demo.product.service;

import com.example.demo.product.dto.CategoriesRequest;
import com.example.demo.product.entity.CategoriesEntity;
import com.example.demo.product.repository.CategoriesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriesService {

    private final CategoriesRepository categoriesRepository;

    public CategoriesService(CategoriesRepository categoriesRepository) {
        this.categoriesRepository = categoriesRepository;
    }

    // 1. ฟังก์ชันดึงข้อมูลหมวดหมู่ทั้งหมด
    public List<CategoriesEntity> getAllCategories() {
        return categoriesRepository.findAll();
    }

    // 2. ฟังก์ชันเพิ่มข้อมูลหมวดหมู่ใหม่
    public CategoriesEntity createCategory(CategoriesRequest request) {
        CategoriesEntity newCategory = new CategoriesEntity();

        // เอาข้อมูลจาก Request (DTO) มาใส่ใน Entity
        newCategory.setName(request.getName());
        newCategory.setDescription(request.getDescription());

        // สั่งบันทึกลง Database
        return categoriesRepository.save(newCategory);
    }

}