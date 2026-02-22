package com.example.demo.common.service;

import com.example.demo.common.entity.BasketEntity;
import com.example.demo.common.repository.BasketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BasketService {

    private final BasketRepository basketRepository;

    public BasketService(BasketRepository basketRepository) {
        this.basketRepository = basketRepository;
    }

    public List<BasketEntity> getAllBaskets() {
        return basketRepository.findAll();
    }
}