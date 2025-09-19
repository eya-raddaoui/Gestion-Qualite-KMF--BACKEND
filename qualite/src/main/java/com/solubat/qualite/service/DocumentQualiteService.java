package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.DocumentQualite;
import com.solubat.qualite.entity.donneDeBase.VersionDocument;
import com.solubat.qualite.web.message.Message;



public interface DocumentQualiteService {
	
	
	public Message saveDocumentQualite(DocumentQualite documentQualite) throws Exception,DataIntegrityViolationException,TransactionSystemException;

	public Message updateDocumentQualite(DocumentQualite documentQualite) throws Exception,DataIntegrityViolationException,TransactionSystemException;
	
	public List<DocumentQualite> listDocumentQualite();
	
	public Page<DocumentQualite> findDocumentQualite(int page, int size);
		
	void deleteById(Long id) throws Exception;
	
	public List<VersionDocument> listversionByDocumentId( Long id);

}
