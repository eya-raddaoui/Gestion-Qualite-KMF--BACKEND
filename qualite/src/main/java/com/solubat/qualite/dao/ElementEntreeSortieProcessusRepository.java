package com.solubat.qualite.dao;

import com.solubat.qualite.entity.donneDeBase.ElementEntreeSortieProcessus;

import jakarta.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
@Transactional

public interface ElementEntreeSortieProcessusRepository extends JpaRepository<ElementEntreeSortieProcessus, Long> {
    boolean existsBySocieteAndCode(Long societe, String code);
    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);
    List<ElementEntreeSortieProcessus> findBySociete(Long societe);
    Page<ElementEntreeSortieProcessus> findBySociete(Long societe, Pageable pageable);
}
