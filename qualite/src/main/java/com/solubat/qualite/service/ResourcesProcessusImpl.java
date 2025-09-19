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

import com.solubat.qualite.dao.ResourceProcessusRepository;
import com.solubat.qualite.dao.TypeProcessusRepository;
import com.solubat.qualite.entity.donneDeBase.ResourcesProcessus;
import com.solubat.qualite.entity.donneDeBase.TypeProcessusQualite;
import com.solubat.qualite.web.message.Message;

@Service
public class ResourcesProcessusImpl implements RessourceProcessusService {

	private final Long account = 1L;
	private final Long societe = 1L;
	private final String hostName = "192.168.111.25";
	

    @Autowired
    private ResourceProcessusRepository resourcesProcessusRepository;
    
    @Autowired
    private TypeProcessusRepository typeProcessusRepository;

    @Override
    public Message saveResourcesProcessus(ResourcesProcessus resource)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        resource.setSociete(societe);
        resource.setCreatedDate(date);
        resource.setCreatedBy(account);
        resource.setCreatedHost(hostName);
        resource.setLastModifiedDate(date);
        resource.setLastModifiedBy(account);
        resource.setLastModifiedHost(hostName);

        boolean exists = resourcesProcessusRepository.existsBySocieteAndCode(societe, resource.getCode());
        if (!exists) {
            resourcesProcessusRepository.save(resource);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public Message updateResourcesProcessus(ResourcesProcessus resource)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        resource.setSociete(societe);
        resource.setLastModifiedDate(date);
        resource.setLastModifiedBy(account);
        resource.setLastModifiedHost(hostName);

        boolean exists = resourcesProcessusRepository.existsBySocieteAndCodeAndIdNot(societe, resource.getCode(), resource.getId());
        if (!exists) {
            resourcesProcessusRepository.save(resource);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public List<ResourcesProcessus> listResourcesProcessus() {
        return resourcesProcessusRepository.findBySociete(societe);
    }

    @Override
    public Page<ResourcesProcessus> findResourcesProcessus(int page, int size) {
        return resourcesProcessusRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        resourcesProcessusRepository.deleteById(id);
    }

	@Override
	public List<ResourcesProcessus> findBySocieteAndTypeprocessus(Long id) {
		
		TypeProcessusQualite type= typeProcessusRepository.findById(id).get();
		
		List<ResourcesProcessus> ressourceProcessus = resourcesProcessusRepository.findBySocieteAndTypeprocessus(societe, type);
		
		return ressourceProcessus;
	}
} 
