package com.example.demo.common.controller;

import com.example.demo.common.dto.ProductReq;
import com.example.demo.common.entity.ProductEntity;
import com.example.demo.common.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    public ResponseEntity<ProductEntity> create(@RequestBody ProductReq req) {
        return ResponseEntity.ok(productService.saveProduct(req));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProductEntity>> getAll() {
        return ResponseEntity.ok(productService.findAll());
    }
    // ... (โค้ดเก่าที่มี create, getAll)

    // 1. API แก้ไขข้อมูล (PUT)
    // URL: http://localhost:8080/api/product/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ProductEntity> update(@PathVariable Long id, @RequestBody ProductReq req) {
        ProductEntity updatedProduct = productService.updateProduct(id, req);
        return ResponseEntity.ok(updatedProduct);
    }

    // 2. API ลบข้อมูล (DELETE)
    // URL: http://localhost:8080/api/product/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok().build(); // ส่งกลับแค่ OK (ไม่มีเนื้อหา)
    }
}