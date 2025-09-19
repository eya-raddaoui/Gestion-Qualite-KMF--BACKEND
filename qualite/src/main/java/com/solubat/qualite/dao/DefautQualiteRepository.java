package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.solubat.qualite.entity.donneDeBase.DefautQualite;

import jakarta.transaction.Transactional;

@Transactional
public interface DefautQualiteRepository extends JpaRepository<DefautQualite, Long> {
    
    boolean existsBySocieteAndCode(@Param("societe") Long societe, @Param("code") String code);
    
    boolean existsBySocieteAndCodeAndIdNot(@Param("societe") Long societe, @Param("code") String code, @Param("id") Long id);
    
    Page<DefautQualite> findBySociete(@Param("societe") Long societe, Pageable pageable);
    
    List<DefautQualite> findBySociete(@Param("societe") Long societe);
}
