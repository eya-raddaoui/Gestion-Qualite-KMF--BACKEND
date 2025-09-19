package com.solubat.qualite.service;

import com.solubat.qualite.dao.IntervenantProcessusRepository;
import com.solubat.qualite.entity.donneDeBase.IntervenantProcessus;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class IntervenantProcessusImpl implements IntervenantProcessusService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    private IntervenantProcessusRepository repository;

    @Override
    public Message save(IntervenantProcessus ip) throws Exception {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        ip.setSociete(societe);
        ip.setCreatedDate(date);
        ip.setCreatedBy(account);
        ip.setCreatedHost(hostName);
        ip.setLastModifiedDate(date);
        ip.setLastModifiedBy(account);
        ip.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCode(societe, ip.getCode());
        if (!exists) {
            repository.save(ip);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public Message update(IntervenantProcessus ip) throws Exception {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        ip.setSociete(societe);
        ip.setLastModifiedDate(date);
        ip.setLastModifiedBy(account);
        ip.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, ip.getCode(), ip.getId());
        if (!exists) {
            repository.save(ip);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public List<IntervenantProcessus> list() {
        return repository.findBySociete(societe);
    }

    @Override
    public Page<IntervenantProcessus> pages(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        repository.deleteById(id);
    }
}