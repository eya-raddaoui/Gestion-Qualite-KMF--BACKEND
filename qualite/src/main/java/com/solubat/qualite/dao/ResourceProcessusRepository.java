package com.solubat.qualite.dao;



import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.solubat.qualite.entity.donneDeBase.ResourcesProcessus;
import com.solubat.qualite.entity.donneDeBase.TypeProcessusQualite;

import jakarta.transaction.Transactional;

@Transactional
public interface ResourceProcessusRepository extends JpaRepository<ResourcesProcessus, Long> {

    boolean existsBySocieteAndCode(@Param("societe") Long societe, @Param("code") String code);

    boolean existsBySocieteAndCodeAndIdNot(@Param("societe") Long societe, @Param("code") String code, @Param("id") Long id);

    @Query(value = """
	        select new ResourcesProcessus(
	            d.createdDate, d.createdBy, d.createdHost,
	            d.lastModifiedDate, d.lastModifiedBy, d.lastModifiedHost,
	            d.id, d.code, d.libelle, d.specifications,
	            td.id, td.code, td.libelle
	        )
	        from ResourcesProcessus d
	        left join d.typeprocessus td
	        where d.societe = :societe
	        """)
    Page<ResourcesProcessus> findBySociete(@Param("societe") Long societe, Pageable pageable);
    
    
   

    @Query(value = """
	        select new ResourcesProcessus(
	            d.createdDate, d.createdBy, d.createdHost,
	            d.lastModifiedDate, d.lastModifiedBy, d.lastModifiedHost,
	            d.id, d.code, d.libelle, d.specifications,
	            td.id, td.code, td.libelle
	        )
	        from ResourcesProcessus d
	        left join d.typeprocessus td
	        where d.societe = :societe
	        """)
    List<ResourcesProcessus> findBySociete(@Param("societe") Long societe);
    
    @Query(value = """
	        select new ResourcesProcessus(
	            d.createdDate, d.createdBy, d.createdHost,
	            d.lastModifiedDate, d.lastModifiedBy, d.lastModifiedHost,
	            d.id, d.code, d.libelle, d.specifications,
	            td.id, td.code, td.libelle
	        )
	        from ResourcesProcessus d
	        left join d.typeprocessus td
	        where d.societe = :societe
	        And  d.typeprocessus= :typeprocessus
	        """)
    
    List<ResourcesProcessus> findBySocieteAndTypeprocessus(@Param("societe") Long societe,@Param("typeprocessus") TypeProcessusQualite typeprocessus);
	

}
