package com.solubat.qualite.dao;

import com.solubat.qualite.entity.donneDeBase.ExigenceLegale;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.transaction.Transactional;

import java.util.List;

@Transactional
public interface ExigenceLegaleRepository extends JpaRepository<ExigenceLegale, Long> {

    boolean existsBySocieteAndCode(Long societe, String code);

    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);

    List<ExigenceLegale> findBySociete(Long societe);

    Page<ExigenceLegale> findBySociete(Long societe, Pageable pageable);
}
