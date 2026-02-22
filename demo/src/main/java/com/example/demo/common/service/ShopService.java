package com.example.demo.common.service;

import com.example.demo.common.entity.ShopEntity;
import com.example.demo.common.repository.ShopRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopService {

    private final ShopRepository shopRepository;

    public ShopService(ShopRepository shopRepository) {
        this.shopRepository = shopRepository;
    }

    public List<ShopEntity> getAllShops() {
        return shopRepository.findAll();
    }
}