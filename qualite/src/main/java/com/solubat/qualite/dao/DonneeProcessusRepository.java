package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.DonneeProcessus;

public interface DonneeProcessusRepository extends JpaRepository<DonneeProcessus, Long>{
	 boolean existsBySocieteAndCode(Long societe, String code);
	    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);
	    List<DonneeProcessus> findBySociete(Long societe);
	    Page<DonneeProcessus> findBySociete(Long societe, Pageable pageable);
}
