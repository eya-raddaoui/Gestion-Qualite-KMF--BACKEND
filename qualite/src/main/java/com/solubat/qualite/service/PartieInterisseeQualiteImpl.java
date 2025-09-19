package com.solubat.qualite.service;

import com.solubat.qualite.dao.PartieInteresserQualiteRepository;
import com.solubat.qualite.entity.donneDeBase.PartieInteresseQualite;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class PartieInterisseeQualiteImpl implements PartieInteresseQualiteService {

    @Autowired
    private PartieInteresserQualiteRepository repository;

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Override
    public Message save(PartieInteresseQualite entity) throws Exception {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        entity.setSociete(societe);
        entity.setCreatedDate(date);
        entity.setCreatedBy(account);
        entity.setCreatedHost(hostName);
        entity.setLastModifiedDate(date);
        entity.setLastModifiedBy(account);
        entity.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCode(societe, entity.getCode());
        if (!exists) {
            repository.save(entity);
        } else {
            response.setMessage("Le code existe déjà!");
        }
        return response;
    }

    @Override
    public Message update(PartieInteresseQualite entity) throws Exception {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        entity.setSociete(societe);
        entity.setLastModifiedDate(date);
        entity.setLastModifiedBy(account);
        entity.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, entity.getCode(), entity.getId());
        if (!exists) {
            repository.save(entity);
        } else {
            response.setMessage("Le code existe déjà!");
        }
        return response;
    }

    @Override
    public List<PartieInteresseQualite> list() {
        return repository.findBySociete(societe);
    }

    @Override
    public Page<PartieInteresseQualite> pages(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        repository.deleteById(id);
    }
}
