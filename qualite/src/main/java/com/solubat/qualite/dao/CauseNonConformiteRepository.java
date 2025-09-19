package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.CauseNonConformite;

import jakarta.transaction.Transactional;

@Transactional

public interface CauseNonConformiteRepository  extends JpaRepository<CauseNonConformite, Long>{

    boolean existsBySocieteAndCode(Long societe, String code);

    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);

    List<CauseNonConformite> findBySociete(Long societe);

    Page<CauseNonConformite> findBySociete(Long societe, Pageable pageable);
}
