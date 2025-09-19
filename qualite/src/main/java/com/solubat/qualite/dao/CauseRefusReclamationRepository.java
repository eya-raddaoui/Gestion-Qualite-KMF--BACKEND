package com.solubat.qualite.dao;

import com.solubat.qualite.entity.donneDeBase.CauseRefusReclamation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.transaction.Transactional;

@Transactional
public interface CauseRefusReclamationRepository extends JpaRepository<CauseRefusReclamation, Long> {
    boolean existsBySocieteAndCode(Long societe, String code);
    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);
    Page<CauseRefusReclamation> findBySociete(Long societe, Pageable pageable);
}
