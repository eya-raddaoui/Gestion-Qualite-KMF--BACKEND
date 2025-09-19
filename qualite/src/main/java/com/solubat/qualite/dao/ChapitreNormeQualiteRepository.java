package com.solubat.qualite.dao;


import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.solubat.qualite.entity.donneDeBase.ChapitreNormeQualite;
import com.solubat.qualite.entity.donneDeBase.NormeDeMangement;

import jakarta.transaction.Transactional;
@Transactional
public interface ChapitreNormeQualiteRepository extends JpaRepository<ChapitreNormeQualite, Long>{
	
	
	 
	public Set<ChapitreNormeQualite> findByNorme(@Param("norme") NormeDeMangement norme);

}
