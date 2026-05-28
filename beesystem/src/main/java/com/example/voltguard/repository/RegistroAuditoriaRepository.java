package com.example.voltguard.repository;

import com.example.voltguard.model.RegistroAuditoria;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistroAuditoriaRepository extends JpaRepository<RegistroAuditoria, Integer> {

    @Override
    @EntityGraph(attributePaths = {"usuario"})
    List<RegistroAuditoria> findAll();

    @EntityGraph(attributePaths = {"usuario"})
    List<RegistroAuditoria> findAllByOrderByDataHoraDesc();
}
