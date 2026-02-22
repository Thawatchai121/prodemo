package com.example.demo.product.dto;

import java.math.BigDecimal;

public class BuyRequest {
    private Long productId; // รหัสสินค้าที่ต้องการซื้อ
    private Integer quantity; // จำนวนที่ต้องการซื้อ
    private BigDecimal userMoney; // เงินที่ลูกค้าจ่ายมา

    // --- Getters & Setters ---
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public BigDecimal getUserMoney() { return userMoney; }
    public void setUserMoney(BigDecimal userMoney) { this.userMoney = userMoney; }
}
