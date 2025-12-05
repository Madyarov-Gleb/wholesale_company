package com.github.MadyarovGleb.wholesale.company.service;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.dto.GoodSalesDTO;
import com.github.MadyarovGleb.wholesale.company.repository.GoodRepository;
import com.github.MadyarovGleb.wholesale.company.repository.SaleRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StatisticsService {

    private final GoodRepository goodRepository;
    private final SaleRepository saleRepository;

    public StatisticsService(GoodRepository goodRepository, SaleRepository saleRepository) {
        this.goodRepository = goodRepository;
        this.saleRepository = saleRepository;
    }

    public List<GoodSalesDTO> getTop5Goods() {
        List<Object[]> rows = goodRepository.getTop5Goods();

        return rows.stream()
                .map(r -> new GoodSalesDTO(
                        ((Number) r[0]).longValue(),
                        (String) r[1],
                        ((Number) r[2]).longValue()
                ))
                .toList();
    }

    public List<Object[]> getSalesByGoodBetweenDates(Long goodId, LocalDate start, LocalDate end) {
        Integer goodIdInt = goodId.intValue(); // приводим к integer
        java.sql.Date sqlStart = start != null ? java.sql.Date.valueOf(start) : null;
        java.sql.Date sqlEnd = end != null ? java.sql.Date.valueOf(end) : null;
        return saleRepository.getSalesByGood(goodIdInt, sqlStart, sqlEnd);
    }

    public List<Good> getAllGoods() {
        return goodRepository.findAll();
    }

}
