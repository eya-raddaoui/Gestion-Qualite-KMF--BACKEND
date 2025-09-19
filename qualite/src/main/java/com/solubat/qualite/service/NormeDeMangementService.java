package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.NormeDeMangement;
import com.solubat.qualite.web.message.Message;

public interface NormeDeMangementService {
	
	
	public Message saveNormeDeMangement(NormeDeMangement normeDeMangement) throws Exception,DataIntegrityViolationException,TransactionSystemException;

	public Message updateNormeDeMangement(NormeDeMangement normeDeMangement) throws Exception,DataIntegrityViolationException,TransactionSystemException;
	
	public List<NormeDeMangement> listNormeDeMangement();
	
	public Page<NormeDeMangement> findNormeDeMangement(int page, int size);
		
	void deleteById(Long id) throws Exception;

}
