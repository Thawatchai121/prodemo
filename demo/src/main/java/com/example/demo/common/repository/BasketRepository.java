package com.example.demo.common.repository;

import com.example.demo.common.entity.BasketEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BasketRepository extends JpaRepository<BasketEntity, Long> {
    // สามารถเพิ่ม Custom Query ได้ในอนาคต เช่น หาตะกร้าของลูกค้าชื่อนี้
    // List<BasketEntity> findByCustomer(String customer);
}