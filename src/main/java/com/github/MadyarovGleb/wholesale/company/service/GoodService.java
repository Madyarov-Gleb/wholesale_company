package com.github.MadyarovGleb.wholesale.company.service;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.repository.GoodRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GoodService {

    private final GoodRepository goodRepository;

    public List<Good> findAll() {
        return goodRepository.findAll();
    }

    public Optional<Good> findById(Long id) {
        return goodRepository.findById(id);
    }

    @Transactional
    public Good create(Good good) {
        return goodRepository.save(good);
    }

    @Transactional
    public Good update(Good good) {
        return goodRepository.save(good);
    }

    @Transactional
    public void delete(Long id) {
        goodRepository.deleteById(id);
    }

    @Transactional
    public Good setPriority(Long id, Double priority) {
        Good good = goodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Good not found"));
        good.setPriority(priority);
        return goodRepository.save(good);
    }
}
