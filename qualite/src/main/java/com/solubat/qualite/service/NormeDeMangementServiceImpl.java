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

import com.solubat.qualite.dao.NormeDeMangementRepository;
import com.solubat.qualite.entity.donneDeBase.NormeDeMangement;
import com.solubat.qualite.web.message.Message;

@Service
public class NormeDeMangementServiceImpl implements NormeDeMangementService{
	
	
	private final Long account = 1L;
	private final Long societe = 1L;
	private final String hostName = "192.168.111.25";
	
	@Autowired
	NormeDeMangementRepository  normeDeMangementRepository;

	@Override
	public Message saveNormeDeMangement(NormeDeMangement normeDeMangement)
			throws Exception, DataIntegrityViolationException, TransactionSystemException {
		      Message response = new Message("true");
		    
			Date date = Calendar.getInstance().getTime();

			normeDeMangement.setSociete(societe);
			normeDeMangement.setCreatedDate(date);
			normeDeMangement.setCreatedBy(account);
			normeDeMangement.setCreatedHost(hostName);
			normeDeMangement.setLastModifiedDate(date);
			normeDeMangement.setLastModifiedBy(account);
			normeDeMangement.setLastModifiedHost(hostName);
			
			
			
				normeDeMangement.getChapitreNorme().forEach( element -> {
					element.setNorme(normeDeMangement);
					if(element.getExigencesChapitre()!= null)
					element.getExigencesChapitre().forEach( ex -> {
						ex.setChapitre(element);
					});
				});
			
			
			
			boolean v_exists = normeDeMangementRepository.existsBySocieteAndCode(societe, normeDeMangement.getCode());
			
			if(v_exists == false)
				normeDeMangementRepository.save(normeDeMangement);
			else
				response.setMessage("Le code existe déjà!");
			return response;
	}

	@Override
	public Message updateNormeDeMangement(NormeDeMangement normeDeMangement)
			 throws Exception, DataIntegrityViolationException, TransactionSystemException {

	    Message response = new Message("true");

	    Date date = Calendar.getInstance().getTime();

	    normeDeMangement.setSociete(societe);
	    normeDeMangement.setLastModifiedDate(date);
	    normeDeMangement.setLastModifiedBy(account);
	    normeDeMangement.setLastModifiedHost(hostName);

	    boolean exists = normeDeMangementRepository.existsBySocieteAndCodeAndIdNot(
	            societe,
	            normeDeMangement.getCode(),
	            normeDeMangement.getId()
	    );

	    if (!exists) {
	        normeDeMangementRepository.save(normeDeMangement);
	    } else {
	        response.setMessage("Le code existe déjà !");
	    }

	    return response;
	}

	@Override
	public List<NormeDeMangement> listNormeDeMangement() {
	    return normeDeMangementRepository.findBySociete(societe);
	}


	@Override
	public Page<NormeDeMangement> findNormeDeMangement(int page, int size) {
	    return normeDeMangementRepository.findBySociete(societe, PageRequest.of(page, size));
	}

	@Override
	public void deleteById(Long id) throws Exception {
	    normeDeMangementRepository.deleteById(id);
	}


}
