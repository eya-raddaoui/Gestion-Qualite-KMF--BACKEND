package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.TypeProcessusQualite;

import jakarta.transaction.Transactional;

@Transactional

public interface TypeProcessusRepository extends JpaRepository<TypeProcessusQualite, Long> {
	    boolean existsBySocieteAndCode(Long societe, String code);
	    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);
	    List<TypeProcessusQualite> findBySociete(Long societe);
	    Page<TypeProcessusQualite> findBySociete(Long societe, Pageable pageable);
	}


