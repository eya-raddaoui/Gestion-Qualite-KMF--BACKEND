package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.solubat.qualite.entity.donneDeBase.NormeDeMangement;

import jakarta.transaction.Transactional;
@Transactional
public interface NormeDeMangementRepository extends JpaRepository<NormeDeMangement, Long>{

	boolean existsBySocieteAndCode(@Param("societe")Long societe,@Param("code")String code);
	
	boolean existsBySocieteAndCodeAndIdNot(@Param("societe")Long societe,@Param("code")String code,@Param("id")Long id);
	
	
	public Page<NormeDeMangement> findBySociete(@Param("societe") Long societe, Pageable pageable);
	
	public List<NormeDeMangement> findBySociete(@Param("societe") Long societe);
}
