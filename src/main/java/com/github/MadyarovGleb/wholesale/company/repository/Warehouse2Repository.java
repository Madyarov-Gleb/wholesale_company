package com.github.MadyarovGleb.wholesale.company.repository;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.dao.Warehouse1;
import com.github.MadyarovGleb.wholesale.company.dao.Warehouse2;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Warehouse2Repository extends JpaRepository<Warehouse2, Long> {

    Optional<Warehouse2> findByGood(Good good);
}
