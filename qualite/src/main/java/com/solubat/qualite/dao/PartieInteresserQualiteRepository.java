package com.solubat.qualite.dao;

import com.solubat.qualite.entity.donneDeBase.PartieInteresseQualite;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartieInteresserQualiteRepository extends JpaRepository<PartieInteresseQualite, Long> {
	boolean existsBySocieteAndCode(Long societe, String code);

	boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);

	List<PartieInteresseQualite> findBySociete(Long societe);

	Page<PartieInteresseQualite> findBySociete(Long societe, org.springframework.data.domain.Pageable pageable);
}
