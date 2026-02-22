package com.example.demo.product.service;

import com.example.demo.product.dto.ProductsRequest;
import com.example.demo.product.entity.ProductsEntity;
import com.example.demo.product.entity.TransactionEntity;
import com.example.demo.product.repository.ProductsRepository;
import com.example.demo.product.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductsService {
    @Autowired
    private TransactionRepository transactionRepository; // ถ้าระบบหาไม่เจอ ให้กด Alt+Enter เพื่อ Import นะครับ
    private final ProductsRepository productsRepository;

    public ProductsService(ProductsRepository productsRepository) {
        this.productsRepository = productsRepository;
    }

    // ดึงข้อมูลทั้งหมด
    public List<ProductsEntity> getAllProducts() {
        return productsRepository.findAll();
    }

    // เพิ่มข้อมูลใหม่
    public ProductsEntity createProduct(ProductsRequest request) {
        ProductsEntity entity = new ProductsEntity();

        entity.setCategoryId(request.getCategoryId());
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setPrice(request.getPrice());
        entity.setStock(request.getStock());

        return productsRepository.save(entity);
    }
    public void deleteProduct(Long id) {
        productsRepository.deleteById(id);
    }
    // ฟังก์ชันสั่งซื้อสินค้า (ดักทุกเคส)
    public Map<String, Object> buyProduct(com.example.demo.product.dto.BuyRequest request) {
        Map<String, Object> result = new HashMap<>();

        // 1. ค้นหาสินค้าจาก DB
        Optional<ProductsEntity> optionalProduct = productsRepository.findById(request.getProductId());
        if (optionalProduct.isEmpty()) {
            result.put("status", "error");
            result.put("message", "ไม่พบสินค้ารหัสนี้ในระบบ");
            return result;
        }

        ProductsEntity product = optionalProduct.get();

        // 2. เช็คว่าสินค้าในสต็อกหมดเกลี้ยงหรือไม่ (สต็อก = 0)
        if (product.getStock() <= 0) {
            result.put("status", "error");
            result.put("message", "ขออภัย สินค้า [" + product.getName() + "] หมดสต็อกแล้ว ไม่สามารถกดซื้อได้ครับ");
            return result;
        }

        // 3. เช็คว่าสต็อกมีพอสำหรับจำนวนที่ต้องการซื้อหรือไม่
        if (product.getStock() < request.getQuantity()) {
            result.put("status", "error");
            result.put("message", "สินค้าไม่พอ! คุณต้องการซื้อ " + request.getQuantity() + " ชิ้น แต่ " + product.getName() + " มีสต็อกเพียง " + product.getStock() + " ชิ้น");
            return result;
        }

        // 4. คำนวณราคารวม (ราคาต่อชิ้น * จำนวนที่ซื้อ)
        BigDecimal quantityDecimal = new BigDecimal(request.getQuantity());
        BigDecimal totalPrice = product.getPrice().multiply(quantityDecimal);

        // 5. เช็คว่าลูกค้ามีเงินพอจ่ายหรือไม่
        if (request.getUserMoney().compareTo(totalPrice) < 0) {
            result.put("status", "error");
            result.put("message", "เงินไม่พอครับ! ราคารวม " + totalPrice + " บาท แต่คุณมีเงินเพียง " + request.getUserMoney() + " บาท");
            return result;
        }

        // 6. ✅ ถ้าผ่านทุกด่าน -> หักสต็อกและบันทึกลงฐานข้อมูล
        product.setStock(product.getStock() - request.getQuantity());
        productsRepository.save(product);

        // 🌟 [เพิ่มใหม่] แอบจดบันทึกประวัติการขายลงตาราง transactions
        TransactionEntity tx = new TransactionEntity(); // ถ้าระบบหาไม่เจอ ให้กด Alt+Enter เพื่อ Import นะครับ
        tx.setProductName(product.getName());
        tx.setQuantity(request.getQuantity());
        tx.setTotalPrice(totalPrice);
        tx.setTransactionDate(java.time.LocalDateTime.now());
        transactionRepository.save(tx);

        // 7. คำนวณเงินทอน
        BigDecimal change = request.getUserMoney().subtract(totalPrice);

        // 8. จัดเตรียมข้อมูลส่งกลับไปบอกลูกค้า
        result.put("status", "success");
        result.put("message", "สั่งซื้อสำเร็จ! 🎉");
        result.put("productName", product.getName());
        result.put("pricePerUnit", product.getPrice());
        result.put("quantityBought", request.getQuantity());
        result.put("totalPrice", totalPrice);
        result.put("moneyReceived", request.getUserMoney());
        result.put("change", change); // เงินทอน
        result.put("remainingStock", product.getStock()); // สต็อกที่เหลืออยู่

        return result;
    }
    // ✏️ อัปเดตข้อมูลสินค้า
    public void updateProduct(Long id, com.example.demo.product.dto.ProductsRequest request) {
        ProductsEntity product = productsRepository.findById(id).orElseThrow();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        // ถ้ามี setCategoryId ก็ใส่เพิ่มได้นะครับ
        productsRepository.save(product);
    }
}