package com.solubat.qualite.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.solubat.qualite.entity.donneDeBase.DocumentQualite;

import jakarta.transaction.Transactional;


@Transactional
public interface DocumentQualiteRepository extends JpaRepository<DocumentQualite, Long> {
	
	boolean existsBySocieteAndCode(@Param("societe")Long societe,@Param("code")String code);
	
	boolean existsBySocieteAndCodeAndIdNot(@Param("societe")Long societe,@Param("code")String code,@Param("id")Long id);
	
	 @Query(value = """
		        select new DocumentQualite(
		            d.createdDate, d.createdBy, d.createdHost,
		            d.lastModifiedDate, d.lastModifiedBy, d.lastModifiedHost,
		            d.id, d.code, d.libelle, d.type, d.specifications,
		            td.id, td.code, td.libelle
		        )
		        from DocumentQualite d
		        left join d.typeDocument td
		        where d.societe = :societe
		        """)
	public Page<DocumentQualite> findBySociete(@Param("societe") Long societe, Pageable pageable);
	
		
	 @Query(value = """
		        select new DocumentQualite(
		            d.createdDate, d.createdBy, d.createdHost,
		            d.lastModifiedDate, d.lastModifiedBy, d.lastModifiedHost,
		            d.id, d.code, d.libelle, d.type, d.specifications,
		            td.id, td.code, td.libelle
		        )
		        from DocumentQualite d
		        left join d.typeDocument td
		        where d.societe = :societe
		        """)
	public List<DocumentQualite> findBySociete(@Param("societe") Long societe);

}
