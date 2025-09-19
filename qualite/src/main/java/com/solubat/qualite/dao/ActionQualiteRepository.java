package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.ActionQualite;

public interface ActionQualiteRepository extends JpaRepository<ActionQualite, Long> {
    boolean existsBySocieteAndCode(Long societe, String code);
    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);
    List<ActionQualite> findBySociete(Long societe);
    Page<ActionQualite> findBySociete(Long societe, Pageable pageable);
}
