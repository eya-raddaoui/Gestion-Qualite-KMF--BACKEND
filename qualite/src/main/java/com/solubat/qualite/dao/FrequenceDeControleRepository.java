package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.FrequenceDeControle;

import jakarta.transaction.Transactional;
@Transactional
public interface FrequenceDeControleRepository  extends JpaRepository<FrequenceDeControle, Long> {
	 boolean existsBySocieteAndCode(Long societe, String code);

	    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);

	    List<FrequenceDeControle> findBySociete(Long societe);

	    Page<FrequenceDeControle> findBySociete(Long societe, Pageable pageable);
}
