package com.github.MadyarovGleb.wholesale.company.repository;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.dao.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {

    List<Sale> findByGood(Good good);

    List<Sale> findByCreateDateBetween(LocalDate start, LocalDate end);

//    @Query("SELECT s.createDate AS date, SUM(s.goodCount) AS total " +
//            "FROM Sale s WHERE s.good.id = :goodId AND s.createDate BETWEEN :start AND :end " +
//            "GROUP BY s.createDate ORDER BY s.createDate")
//    List<Object[]> findSalesByGoodBetweenDates(@Param("goodId") Long goodId,
//                                               @Param("start") LocalDate start,
//                                               @Param("end") LocalDate end);

    @Query(
            value = "SELECT * FROM get_sales_by_good(:goodId, :start, :end)",
            nativeQuery = true
    )
    List<Object[]> getSalesByGood(
            @Param("goodId") Integer goodId, // <-- используем Integer
            @Param("start") java.sql.Date start,
            @Param("end") java.sql.Date end
    );
}

