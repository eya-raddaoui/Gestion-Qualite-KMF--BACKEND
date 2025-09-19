package com.solubat.qualite.dao;
import com.solubat.qualite.entity.donneDeBase.Constat;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ConstatRepository extends JpaRepository<Constat, Long> {

    boolean existsBySocieteAndCode(Long societe, String code);
    boolean existsBySocieteAndCodeAndIdNot(Long societe, String code, Long id);
    List<Constat> findBySociete(Long societe);
    Page<Constat> findBySociete(Long societe, Pageable pageable);

}
