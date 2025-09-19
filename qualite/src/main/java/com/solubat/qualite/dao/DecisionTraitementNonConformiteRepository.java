package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.DecisionTraitementNonConformite;

import jakarta.transaction.Transactional;
@Transactional
public interface DecisionTraitementNonConformiteRepository  extends JpaRepository<DecisionTraitementNonConformite, Long> {
	
	    boolean existsBySocieteAndCode(Long societe, String code);
	    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);
	    List<DecisionTraitementNonConformite> findBySociete(Long societe);
	    Page<DecisionTraitementNonConformite> findBySociete(Long societe, Pageable pageable);
	}


