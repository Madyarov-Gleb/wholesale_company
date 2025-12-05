package com.github.MadyarovGleb.wholesale.company.service;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.dao.Warehouse1;
import com.github.MadyarovGleb.wholesale.company.dao.Warehouse2;
import com.github.MadyarovGleb.wholesale.company.repository.Warehouse1Repository;
import com.github.MadyarovGleb.wholesale.company.repository.Warehouse2Repository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final Warehouse1Repository warehouse1Repository;
    private final Warehouse2Repository warehouse2Repository;
    private final GoodService goodService;

    public Optional<Warehouse1> getWarehouse1ByGood(Good good) {
        return warehouse1Repository.findByGood(good);
    }

    public Optional<Warehouse2> getWarehouse2ByGood(Good good) {
        return warehouse2Repository.findByGood(good);
    }

    @Transactional
    public void removeGoods(Good good, int quantity) {
        Warehouse1 w1 = warehouse1Repository.findByGood(good)
                .orElseThrow(() -> new RuntimeException("Good not found in Warehouse1"));

        int remaining = quantity;

        int w1Count = w1.getGoodCount();
        if (w1Count >= remaining) {
            w1.setGoodCount(w1Count - remaining);
            warehouse1Repository.save(w1);
            return;
        } else {
            remaining -= w1Count;
            w1.setGoodCount(0);
            warehouse1Repository.save(w1);
        }

        Warehouse2 w2 = warehouse2Repository.findByGood(good)
                .orElseThrow(() -> new RuntimeException("Good not found in Warehouse2"));

        int w2Count = w2.getGoodCount();
        if (w2Count >= remaining) {
            w2.setGoodCount(w2Count - remaining);
            warehouse2Repository.save(w2);
        } else {
            throw new RuntimeException("Not enough goods in the warehouses");
        }
    }

    @Transactional
    public void addToWarehouse(Long goodId, int warehouse1Count, int warehouse2Count) {
        Good good = goodService.findById(goodId)
                .orElseThrow(() -> new RuntimeException("Good not found"));

        Warehouse1 w1 = warehouse1Repository.findByGood(good)
                .orElse(new Warehouse1(null, good, 0));
        w1.setGoodCount(w1.getGoodCount() + warehouse1Count);
        warehouse1Repository.save(w1);

        Warehouse2 w2 = warehouse2Repository.findByGood(good)
                .orElse(new Warehouse2(null, good, 0));
        w2.setGoodCount(w2.getGoodCount() + warehouse2Count);
        warehouse2Repository.save(w2);
    }

    public int getTotalQuantity(Good good) {
        int w1Count = warehouse1Repository.findByGood(good).map(Warehouse1::getGoodCount).orElse(0);
        int w2Count = warehouse2Repository.findByGood(good).map(Warehouse2::getGoodCount).orElse(0);
        return w1Count + w2Count;
    }

    public int getWarehouse1CountSafe(Good good) {
        return warehouse1Repository.findByGood(good).map(Warehouse1::getGoodCount).orElse(0);
    }

    public int getWarehouse2CountSafe(Good good) {
        return warehouse2Repository.findByGood(good).map(Warehouse2::getGoodCount).orElse(0);
    }

}
