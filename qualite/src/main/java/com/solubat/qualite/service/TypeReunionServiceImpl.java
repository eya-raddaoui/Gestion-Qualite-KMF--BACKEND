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

import com.solubat.qualite.dao.TypeReunionRepository;
import com.solubat.qualite.entity.donneDeBase.TypeReunion;
import com.solubat.qualite.web.message.Message;

@Service
public class TypeReunionServiceImpl implements TypeReunionService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    private TypeReunionRepository repository;

    @Override
    public Message saveTypeReunion(TypeReunion typeReunion)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        typeReunion.setSociete(societe);
        typeReunion.setCreatedDate(date);
        typeReunion.setCreatedBy(account);
        typeReunion.setCreatedHost(hostName);
        typeReunion.setLastModifiedDate(date);
        typeReunion.setLastModifiedBy(account);
        typeReunion.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCode(societe, typeReunion.getCode());

        if (!exists)
            repository.save(typeReunion);
        else
            response.setMessage("Le code existe déjà!");
        return response;
    }

    @Override
    public Message updateTypeReunion(TypeReunion typeReunion)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        typeReunion.setSociete(societe);
        typeReunion.setLastModifiedDate(date);
        typeReunion.setLastModifiedBy(account);
        typeReunion.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, typeReunion.getCode(), typeReunion.getId());

        if (!exists)
            repository.save(typeReunion);
        else
            response.setMessage("Le code existe déjà!");
        return response;
    }

    @Override
    public List<TypeReunion> listTypeReunion() {
        return repository.findBySociete(societe);
    }

    @Override
    public Page<TypeReunion> findTypeReunion(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        repository.deleteById(id);
    }
}
