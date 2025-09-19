package com.solubat.qualite.service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.dao.DocumentQualiteRepository;
import com.solubat.qualite.dao.VersionDocumentRepository;
import com.solubat.qualite.entity.donneDeBase.DocumentQualite;
import com.solubat.qualite.entity.donneDeBase.VersionDocument;
import com.solubat.qualite.web.message.Message;

@Service
public class DocumentQualiteServiceImpl implements DocumentQualiteService {
	
	
	
	
	private final Long account = 1L;
	private final Long societe = 1L;
	private final String hostName = "192.168.111.25";
	
	@Autowired
	DocumentQualiteRepository documentQualiteRepository;
	@Autowired
	VersionDocumentRepository versionDocumentRepository;

	@Override
	public Message saveDocumentQualite(DocumentQualite documentQualite)
			throws Exception, DataIntegrityViolationException, TransactionSystemException {
		
		    Message response = new Message("true");
		    
			Date date = Calendar.getInstance().getTime();

			documentQualite.setSociete(societe);
			documentQualite.setCreatedDate(date);
			documentQualite.setCreatedBy(account);
			documentQualite.setCreatedHost(hostName);
			documentQualite.setLastModifiedDate(date);
			documentQualite.setLastModifiedBy(account);
			documentQualite.setLastModifiedHost(hostName);
			
			
			documentQualite.getVersion().forEach(v ->{
				v.setDocument(documentQualite);
			});
		
			boolean v_exists = documentQualiteRepository.existsBySocieteAndCode(societe, documentQualite.getCode());
			
			if(v_exists == false)
				documentQualiteRepository.save(documentQualite);
			else
				response.setMessage("Le code existe déjà!");
			return response;
	}

	@Override
	public Message updateDocumentQualite(DocumentQualite documentQualite)
			throws Exception, DataIntegrityViolationException, TransactionSystemException {
		
       Message response = new Message("true");
	    
		Date date = Calendar.getInstance().getTime();

		documentQualite.setSociete(societe);
		documentQualite.setLastModifiedDate(date);
		documentQualite.setLastModifiedBy(account);
		documentQualite.setLastModifiedHost(hostName);
		
		documentQualite.getVersion().forEach(v ->{
			v.setDocument(documentQualite);
		});
	
		boolean v_exists = documentQualiteRepository.existsBySocieteAndCodeAndIdNot(societe, documentQualite.getCode(),documentQualite.getId());
		
		if(v_exists == false)
			documentQualiteRepository.save(documentQualite);
		else
			response.setMessage("Le code existe déjà!");
		return response;
	}

	@Override
	public List<DocumentQualite> listDocumentQualite() {
		return documentQualiteRepository.findBySociete(societe);
	}

	@Override
	public Page<DocumentQualite> findDocumentQualite(int page, int size) {
		
		 Page<DocumentQualite>  document =documentQualiteRepository.findBySociete(societe, PageRequest.of(page, size));
		 
		 document.getContent().forEach(d ->{
			 
			 d.setVersion(versionDocumentRepository.findByDocumentId(d.getId()));
		 });
		
		return document;
	}

	@Override
	public void deleteById(Long id) throws Exception {
		
		documentQualiteRepository.deleteById(id);
	}

	@Override
	public List<VersionDocument> listversionByDocumentId(Long id) {
		List<VersionDocument> version=versionDocumentRepository.listversionByDocumentId(id);
		return version;
	}

}
