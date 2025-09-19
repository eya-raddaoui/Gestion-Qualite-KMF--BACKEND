package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.RisqueEtOpportunite;

import jakarta.transaction.Transactional;
@Transactional
public interface RisqueEtOpportuniteRepository  extends JpaRepository<RisqueEtOpportunite, Long>{
	 boolean existsBySocieteAndCode(Long societe, String code);

	    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);

	    List<RisqueEtOpportunite> findBySociete(Long societe);

	    Page<RisqueEtOpportunite> findBySociete(Long societe, org.springframework.data.domain.Pageable pageable);
	}

