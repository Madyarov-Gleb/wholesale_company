package com.github.MadyarovGleb.wholesale.company.repository;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GoodRepository extends JpaRepository<Good, Long> {

    @Query(
            value = "SELECT * FROM get_top5_goods()",
            nativeQuery = true
    )
    List<Object[]> getTop5Goods();
}
