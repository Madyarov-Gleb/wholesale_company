package com.github.MadyarovGleb.wholesale.company.repository;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.dao.Warehouse1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Warehouse1Repository extends JpaRepository<Warehouse1, Long> {

    Optional<Warehouse1> findByGood(Good good);
}
