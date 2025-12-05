package com.github.MadyarovGleb.wholesale.company.repository;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.dto.GoodSalesDTO;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GoodRepository extends JpaRepository<Good, Long> {

//    @Query("SELECT new com.github.MadyarovGleb.wholesale.company.dto.GoodSalesDTO(g.id, g.name, SUM(s.goodCount)) " +
//            "FROM Good g JOIN Sale s ON g.id = s.good.id " +
//            "GROUP BY g.id, g.name " +
//            "ORDER BY SUM(s.goodCount) DESC")
//    List<GoodSalesDTO> findTop5PopularGoods(Pageable pageable);

    @Query(
            value = "SELECT * FROM get_top5_goods()",
            nativeQuery = true
    )
    List<Object[]> getTop5Goods();
}
