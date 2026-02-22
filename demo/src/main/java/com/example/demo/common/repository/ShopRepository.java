package com.example.demo.common.repository;

import com.example.demo.common.entity.ShopEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShopRepository extends JpaRepository<ShopEntity, Long> {
    // ตัวอย่าง: ถ้าอยากค้นหาร้านที่ยังเปิดอยู่ (active = true)
    // List<ShopEntity> findByActiveTrue();
}