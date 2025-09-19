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

import com.solubat.qualite.dao.FrequenceDeControleRepository;
import com.solubat.qualite.entity.donneDeBase.FrequenceDeControle;
import com.solubat.qualite.web.message.Message;

@Service
public class FrequenceDeControleServiceImpl implements FrequenceDeControleService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    FrequenceDeControleRepository repository;

    @Override
    public Message save(FrequenceDeControle f)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        f.setSociete(societe);
        f.setCreatedDate(now);
        f.setCreatedBy(account);
        f.setCreatedHost(hostName);
        f.setLastModifiedDate(now);
        f.setLastModifiedBy(account);
        f.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCode(societe, f.getCode());

        if (!exists)
            repository.save(f);
        else
            response.setMessage("Le code existe déjà !");

        return response;
    }

    @Override
    public Message update(FrequenceDeControle f)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        f.setSociete(societe);
        f.setLastModifiedDate(now);
        f.setLastModifiedBy(account);
        f.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, f.getCode(), f.getId());

        if (!exists)
            repository.save(f);
        else
            response.setMessage("Le code existe déjà !");

        return response;
    }

    @Override
    public List<FrequenceDeControle> list() {
        return repository.findBySociete(societe);
    }

    @Override
    public Page<FrequenceDeControle> find(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        repository.deleteById(id);
    }
}
