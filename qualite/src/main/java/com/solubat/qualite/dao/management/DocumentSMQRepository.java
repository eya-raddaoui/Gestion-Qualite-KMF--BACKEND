package com.solubat.qualite.dao.management;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import com.solubat.qualite.entity.donneDeBase.VersionDocument;
import com.solubat.qualite.entity.mangement.entity.DocumentSMQ;

public interface DocumentSMQRepository extends JpaRepository<DocumentSMQ, Long> {
	
	
	boolean existsBySocieteAndVersionDocument(@Param("societe")Long societe,@Param("versionDocument")VersionDocument versionDocument);

	 List<DocumentSMQ> findBySociete(Long societe);
	
	 @Query("""
			    select new DocumentSMQ(
			        smq.createdDate,
			        smq.createdBy,
			        smq.createdHost,
			        smq.lastModifiedDate,
			        smq.lastModifiedBy,
			        smq.lastModifiedHost,
			        smq.id,
			        doc.id,doc.code,doc.libelle,doc.type,doc.specifications,
			        v.id,
			        v.version,
			        v.dateVersion,
			        v.nomDoc,
			        p.id,
			        p.code,
			        p.libelle,tp.id,tp.code,tp.libelle
			    )
			    from DocumentSMQ smq
			    LEFT join smq.versionDocument v
			    LEFT join v.document doc
			    left join smq.processus p
			    left join p.typeprocessus tp
			    where doc.societe = :societe
			""")
			Page<DocumentSMQ> findBySociete(@Param("societe") Long societe, Pageable pageable);

}
