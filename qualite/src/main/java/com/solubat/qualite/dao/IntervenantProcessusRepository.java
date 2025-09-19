package com.solubat.qualite.dao;

import com.solubat.qualite.entity.donneDeBase.IntervenantProcessus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IntervenantProcessusRepository extends JpaRepository<IntervenantProcessus, Long> {

    boolean existsBySocieteAndCode(Long societe, String code);

    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);

    Page<IntervenantProcessus> findBySociete(Long societe, Pageable pageable);

    List<IntervenantProcessus> findBySociete(Long societe);
}
