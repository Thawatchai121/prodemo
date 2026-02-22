package com.example.demo.product.controller;

import com.example.demo.product.dto.BuyRequest;
import com.example.demo.product.dto.ProductsRequest;
import com.example.demo.product.entity.ProductsEntity;
import com.example.demo.product.service.ProductsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/products")
public class ProductsController {

    private final ProductsService productsService;

    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }

    // URL: GET http://localhost:8080/api/products
    @GetMapping
    public List<ProductsEntity> getAllProducts() {
        return productsService.getAllProducts();
    }

    // URL: POST http://localhost:8080/api/products/create
    @PostMapping("/create")
    public ProductsEntity createProduct(@RequestBody ProductsRequest request) {
        return productsService.createProduct(request);
    }
    // URL: DELETE http://localhost:8080/api/products/delete/{id}
    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productsService.deleteProduct(id);
    }
    @PostMapping("/buy")
    public ResponseEntity<Map<String, Object>> buyProduct(@RequestBody BuyRequest request) {
        Map<String, Object> response = productsService.buyProduct(request);

        // ถ้าสถานะเป็น error ให้ส่ง HTTP 400 Bad Request กลับไป
        if ("error".equals(response.get("status"))) {
            return ResponseEntity.badRequest().body(response);
        }

        // ถ้าสำเร็จส่ง HTTP 200 OK กลับไปพร้อมรายละเอียด
        return ResponseEntity.ok(response);
    }
    // URL: PUT http://localhost:8080/api/products/update/{id}
    @PutMapping("/update/{id}")
    public void updateProduct(@PathVariable Long id, @RequestBody com.example.demo.product.dto.ProductsRequest request) {
        productsService.updateProduct(id, request);
    }
}


