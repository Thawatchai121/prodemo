package com.example.demo.product.controller;

import com.example.demo.product.dto.CategoriesRequest;
import com.example.demo.product.entity.CategoriesEntity;
import com.example.demo.product.service.CategoriesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/categories")

public class CategoriesController {

    private final CategoriesService categoriesService;

    public CategoriesController(CategoriesService categoriesService) {
        this.categoriesService = categoriesService;
    }

    // ดึงข้อมูล: เรียกด้วย GET -> http://localhost:8080/api/categories
    @GetMapping
    public List<CategoriesEntity> getAllCategories() {
        return categoriesService.getAllCategories();
    }

    // เพิ่มข้อมูล: เรียกด้วย POST -> http://localhost:8080/api/categories/create
    @PostMapping("/create")
    public CategoriesEntity createCategory(@RequestBody CategoriesRequest request) {
        return categoriesService.createCategory(request);
    }

}