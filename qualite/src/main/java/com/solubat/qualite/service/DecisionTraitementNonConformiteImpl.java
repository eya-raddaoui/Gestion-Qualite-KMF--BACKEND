package com.solubat.qualite.service;

import com.solubat.qualite.dao.DecisionTraitementNonConformiteRepository;
import com.solubat.qualite.entity.donneDeBase.DecisionTraitementNonConformite;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class DecisionTraitementNonConformiteImpl implements DecisionTraitementNonConformiteService {

    private final Long societe = 1L;
    private final Long account = 1L;
    private final String host = "192.168.111.25";

    @Autowired
    private DecisionTraitementNonConformiteRepository repository;

    @Override
    public Page<DecisionTraitementNonConformite> findAll(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public Message save(DecisionTraitementNonConformite decision) {
        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        decision.setSociete(societe);
        decision.setCreatedDate(now);
        decision.setCreatedBy(account);
        decision.setCreatedHost(host);
        decision.setLastModifiedDate(now);
        decision.setLastModifiedBy(account);
        decision.setLastModifiedHost(host);

        boolean exists = repository.existsBySocieteAndCode(societe, decision.getCode());

        if (!exists) {
            repository.save(decision);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public Message update(DecisionTraitementNonConformite decision) {
        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        decision.setSociete(societe);
        decision.setLastModifiedDate(now);
        decision.setLastModifiedBy(account);
        decision.setLastModifiedHost(host);

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, decision.getCode(), decision.getId());

        if (!exists) {
            repository.save(decision);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<DecisionTraitementNonConformite> findAll() {
        return repository.findBySociete(societe, PageRequest.of(0, Integer.MAX_VALUE)).getContent();
    }
}
