package com.solubat.qualite.dao;

import java.util.List;
import java.util.Set;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import com.solubat.qualite.entity.donneDeBase.VersionDocument;

public interface VersionDocumentRepository extends JpaRepository<VersionDocument, Long>{
	
	
	

	@Query("""
		    select new VersionDocument(
		        v.createdDate, v.createdBy, v.createdHost,
		        v.lastModifiedDate, v.lastModifiedBy, v.lastModifiedHost,
		        v.id, v.dateVersion, v.version, v.nomDoc
		    )
		    from VersionDocument v
		    join v.document d
		    where d.id = :id
		""")
		public Set<VersionDocument> findByDocumentId(@Param("id") Long id);

	/*@Query("""
		    select new VersionDocument(
		        v.id, v.dateVersion, v.version, v.nomDoc
		    )
		    from VersionDocument v
		    join v.document d
		    where d.id = :documentId
		      and not exists (
		          select 1
		          from DocumentSMQ dm
		          where dm.versionDocument = v
		      )
		    order by v.dateVersion desc
		""")
		public List<VersionDocument> listversionByDocumentId(@Param("id") Long id);*/
	
	
	@Query("""
		    select new VersionDocument(
		       
		        v.id, v.dateVersion, v.version, v.nomDoc
		    )
		    from VersionDocument v
		    join v.document d
		    where d.id = :id
		    order by v.dateVersion desc
		""")
		public List<VersionDocument> listversionByDocumentId(@Param("id") Long id);
	
	
	
	/*@Query("""
		    select new com.yourapp.dto.VersionDocumentView(
		        v.id, v.dateVersion, v.version, v.nomDoc
		    )
		    from VersionDocument v
		    join v.document d
		    where d.id = :documentId
		      and not exists (
		          select 1
		          from DocumentSMQ dm
		          where dm.versionDocument = v
		      )
		    order by v.dateVersion desc
		""")
		public List<VersionDocument> listversionByDocumentIdAndNotUse(@Param("id") Long id);*/

	

}
