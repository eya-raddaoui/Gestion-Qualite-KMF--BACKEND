package com.solubat.qualite.service.manegement.Imanegement;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.ActionQualite;
import com.solubat.qualite.entity.mangement.entity.DocumentSMQ;
import com.solubat.qualite.web.message.Message;

public interface DocumentSMQService {
	Message saveActionQualite(DocumentSMQ documentsmq)
	        throws Exception, DataIntegrityViolationException, TransactionSystemException;

	    Message updateActionQualite(DocumentSMQ documentsmq)
	        throws Exception, DataIntegrityViolationException, TransactionSystemException;

	    List<DocumentSMQ> listDocumentSMQ();

	    Page<DocumentSMQ> findDocumentSMQ(int page, int size);

	    void deleteById(Long id) throws Exception;

		Message updatedocumentSMQ(DocumentSMQ a);
}
