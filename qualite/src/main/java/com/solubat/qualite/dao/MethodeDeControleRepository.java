package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.MethodeDeControle;

import jakarta.transaction.Transactional;
@Transactional
public interface MethodeDeControleRepository  extends JpaRepository<MethodeDeControle, Long>{
	 boolean existsBySocieteAndCode(Long societe, String code);
	    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);
	    List<MethodeDeControle> findBySociete(Long societe);
	    Page<MethodeDeControle> findBySociete(Long societe, Pageable pageable);
}
