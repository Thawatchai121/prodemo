package com.example.demo.common.repository;

import com.example.demo.common.entity.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<ItemEntity, Long> {
    // ตัวอย่าง: ถ้าอยากค้นหาสินค้าตามหมวดหมู่ (category)
    // List<ItemEntity> findByCategory(String category);
}