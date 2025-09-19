package com.solubat.qualite.service;

import com.solubat.qualite.dao.IndicateurDeQualiteRepository;
import com.solubat.qualite.entity.donneDeBase.IndicateurDeQualite;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class IndicateurDeQualiteImpl implements IndicateurDeQualiteService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    private IndicateurDeQualiteRepository repository;

    @Override
    public Message save(IndicateurDeQualite indicateur) throws Exception {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        indicateur.setSociete(societe);
        indicateur.setCreatedDate(date);
        indicateur.setCreatedBy(account);
        indicateur.setCreatedHost(hostName);
        indicateur.setLastModifiedDate(date);
        indicateur.setLastModifiedBy(account);
        indicateur.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCode(societe, indicateur.getCode());
        if (!exists) {
            repository.save(indicateur);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public Message update(IndicateurDeQualite indicateur) throws Exception {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        indicateur.setSociete(societe);
        indicateur.setLastModifiedDate(date);
        indicateur.setLastModifiedBy(account);
        indicateur.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, indicateur.getCode(), indicateur.getId());
        if (!exists) {
            repository.save(indicateur);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public List<IndicateurDeQualite> list() {
        return repository.findBySociete(societe);
    }

    @Override
    public Page<IndicateurDeQualite> pages(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        repository.deleteById(id);
    }
}
