package com.solubat.qualite.dao;

import com.solubat.qualite.entity.donneDeBase.IndicateurDeQualite;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import jakarta.transaction.Transactional;
import java.util.List;

@Transactional
public interface IndicateurDeQualiteRepository extends JpaRepository<IndicateurDeQualite, Long> {

    boolean existsBySocieteAndCode(Long societe, String code);

    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);

    List<IndicateurDeQualite> findBySociete(Long societe);

    Page<IndicateurDeQualite> findBySociete(Long societe, Pageable pageable);
}
