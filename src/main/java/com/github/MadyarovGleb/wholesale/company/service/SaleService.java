package com.github.MadyarovGleb.wholesale.company.service;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.dao.Sale;
import com.github.MadyarovGleb.wholesale.company.repository.SaleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleService {

    private final SaleRepository saleRepository;
    private final WarehouseService warehouseService;

    @Transactional
    public Sale createSale(Good good, int quantity) {
        int total = warehouseService.getTotalQuantity(good);
        if (quantity > total) {
            throw new RuntimeException("Not enough goods in the warehouses");
        }

        warehouseService.removeGoods(good, quantity);

        Sale sale = Sale.builder()
                .good(good)
                .goodCount(quantity)
                .createDate(LocalDate.now())
                .build();

        return saleRepository.save(sale);
    }

    public List<Sale> findByGood(Good good) {
        return saleRepository.findByGood(good);
    }

    public List<Sale> findByPeriod(LocalDate start, LocalDate end) {
        return saleRepository.findByCreateDateBetween(start, end);
    }

    public List<Sale> findAll() {
        return saleRepository.findAll();
    }
}
