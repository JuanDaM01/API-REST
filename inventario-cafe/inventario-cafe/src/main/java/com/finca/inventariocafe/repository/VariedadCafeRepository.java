package com.finca.inventariocafe.repository;

import com.finca.inventariocafe.entity.VariedadCafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface VariedadCafeRepository extends JpaRepository<VariedadCafe, Long> {
    Optional<VariedadCafe> findByNombre(String nombre);
    boolean existsByNombre(String nombre);
}