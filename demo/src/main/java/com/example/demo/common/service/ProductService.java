package com.example.demo.common.service;

import com.example.demo.common.dto.ProductReq;
import com.example.demo.common.entity.ProductEntity;
import com.example.demo.common.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // ฟังก์ชันบันทึกข้อมูล
    public ProductEntity saveProduct(ProductReq req) {
        ProductEntity entity = new ProductEntity();
        entity.setProductCode(req.getProductCode());
        entity.setProductName(req.getProductName());
        entity.setPrice(req.getPrice());
        entity.setStock(req.getStock());
        entity.setStatus(req.getStatus());

        return productRepository.save(entity);
    }

    // ฟังก์ชันดึงข้อมูลทั้งหมด
    public List<ProductEntity> findAll() {
        return productRepository.findAll();
    }
    // ... (โค้ดเก่าที่มี saveProduct, findAll)

    // 1. ฟังก์ชันแก้ไขข้อมูล (Update)
    public ProductEntity updateProduct(Long id, ProductReq req) {
        // ค้นหาข้อมูลเดิมก่อนว่ามีไหม
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ไม่พบสินค้า ID: " + id));

        // เอาค่าใหม่ทับค่าเดิม
        entity.setProductCode(req.getProductCode());
        entity.setProductName(req.getProductName());
        entity.setPrice(req.getPrice());
        entity.setStock(req.getStock());
        entity.setStatus(req.getStatus());

        // บันทึกทับลงไป
        return productRepository.save(entity);
    }

    // 2. ฟังก์ชันลบข้อมูล (Delete)
    public void deleteProduct(Long id) {
        // เช็คก่อนว่ามีไหม (ถ้าไม่มีให้แจ้ง Error)
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("ไม่พบสินค้า ID: " + id);
        }
        // ลบทิ้ง
        productRepository.deleteById(id);
    }

}
