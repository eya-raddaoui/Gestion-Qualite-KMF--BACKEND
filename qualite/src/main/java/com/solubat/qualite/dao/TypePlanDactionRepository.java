package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.TypePlanDaction;

import jakarta.transaction.Transactional;

@Transactional
public interface TypePlanDactionRepository extends JpaRepository<TypePlanDaction, Long> {

    boolean existsBySocieteAndCode(Long societe, String code);

    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);

    List<TypePlanDaction> findBySociete(Long societe);

    Page<TypePlanDaction> findBySociete(Long societe, Pageable pageable);
}
