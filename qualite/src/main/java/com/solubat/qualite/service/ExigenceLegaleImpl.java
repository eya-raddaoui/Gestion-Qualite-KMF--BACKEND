package com.solubat.qualite.service;

import com.solubat.qualite.dao.ExigenceLegaleRepository;
import com.solubat.qualite.entity.donneDeBase.ExigenceLegale;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class ExigenceLegaleImpl implements ExigenceLegaleService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    private ExigenceLegaleRepository repository;

    @Override
    public Message save(ExigenceLegale exigence) throws Exception {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        exigence.setSociete(societe);
        exigence.setCreatedDate(date);
        exigence.setCreatedBy(account);
        exigence.setCreatedHost(hostName);
        exigence.setLastModifiedDate(date);
        exigence.setLastModifiedBy(account);
        exigence.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCode(societe, exigence.getCode());
        if (!exists) {
            repository.save(exigence);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public Message update(ExigenceLegale exigence) throws Exception {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        exigence.setSociete(societe);
        exigence.setLastModifiedDate(date);
        exigence.setLastModifiedBy(account);
        exigence.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, exigence.getCode(), exigence.getId());
        if (!exists) {
            repository.save(exigence);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public List<ExigenceLegale> list() {
        return repository.findBySociete(societe);
    }

    @Override
    public Page<ExigenceLegale> pages(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        repository.deleteById(id);
    }
}
