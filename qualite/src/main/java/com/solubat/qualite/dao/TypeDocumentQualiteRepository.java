package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.solubat.qualite.entity.donneDeBase.TypeDocumentQualite;

import jakarta.transaction.Transactional;

@Transactional
public interface TypeDocumentQualiteRepository extends JpaRepository<TypeDocumentQualite, Long> {
    boolean existsBySocieteAndCode(Long societe, String code);

    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);

    List<TypeDocumentQualite> findBySociete(Long societe);

    Page<TypeDocumentQualite> findBySociete(Long societe, Pageable pageable);
}
