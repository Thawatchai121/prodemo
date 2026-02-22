package com.example.demo.common.dto;

public class ProductReq {

    private String productCode;
    private String productName;
    private Double price;
    private Integer stock;
    private String status;

    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
} //ทำอัพเดทและดีลิตเพิ่ม (การบ้าน)