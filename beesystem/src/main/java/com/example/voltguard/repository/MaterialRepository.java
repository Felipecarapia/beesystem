package com.example.voltguard.repository;

import com.example.voltguard.model.Material;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaterialRepository extends JpaRepository<Material, Integer> {

    Optional<Material> findByNomeIgnoreCase(String nome);

    List<Material> findAllByOrderByNomeAsc();

    List<Material> findAllByOrderByDataValidadeAscNomeAsc();
}
