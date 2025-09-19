package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.DomaineInspection;

import jakarta.transaction.Transactional;
@Transactional
public interface DomaineInspectionRepository2  extends JpaRepository<DomaineInspection, Long> {
	boolean existsBySocieteAndCode(Long societe, String code);
    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);
    List<DomaineInspection> findBySociete(Long societe);
    Page<DomaineInspection> findBySociete(Long societe, Pageable pageable);
}
