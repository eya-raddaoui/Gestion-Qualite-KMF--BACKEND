package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.TypeDocumentQualite;
import com.solubat.qualite.web.message.Message;

public interface TypeDocumentQualiteService {
	Message saveTypeDocumentQualite(TypeDocumentQualite typeDocumentQualite)
	        throws Exception, DataIntegrityViolationException, TransactionSystemException;

	    Message updateTypeDocumentQualite(TypeDocumentQualite typeDocumentQualite)
	        throws Exception, DataIntegrityViolationException, TransactionSystemException;

	    List<TypeDocumentQualite> listTypeDocumentQualite();

	    Page<TypeDocumentQualite> findTypeDocumentQualite(int page, int size);

	    void deleteById(Long id) throws Exception;
	}

