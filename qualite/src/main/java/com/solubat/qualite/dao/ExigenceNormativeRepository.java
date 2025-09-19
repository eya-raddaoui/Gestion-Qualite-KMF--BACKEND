package com.solubat.qualite.dao;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.transaction.Transactional;
import com.solubat.qualite.entity.donneDeBase.ExigenceNormative;

@Transactional
public interface ExigenceNormativeRepository extends JpaRepository<ExigenceNormative, Long> {
    boolean existsBySocieteAndCode(Long societe, String code);
    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);
    List<ExigenceNormative> findBySociete(Long societe);
    Page<ExigenceNormative> findBySociete(Long societe, Pageable pageable);
}
