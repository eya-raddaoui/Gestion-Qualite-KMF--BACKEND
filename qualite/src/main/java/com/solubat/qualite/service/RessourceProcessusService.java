package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;

import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.ResourcesProcessus;
import com.solubat.qualite.entity.donneDeBase.TypeProcessusQualite;
import com.solubat.qualite.web.message.Message;

public interface RessourceProcessusService {
	Message saveResourcesProcessus(ResourcesProcessus resourcesProcessus)
	        throws Exception, DataIntegrityViolationException, TransactionSystemException;

	    Message updateResourcesProcessus(ResourcesProcessus resourcesProcessus)
	        throws Exception, DataIntegrityViolationException, TransactionSystemException;

	    List<ResourcesProcessus> listResourcesProcessus();
	    
	    List<ResourcesProcessus> findBySocieteAndTypeprocessus( Long id);

	    Page<ResourcesProcessus> findResourcesProcessus(int page, int size);

	    void deleteById(Long id) throws Exception;
}
