package com.solubat.qualite.service;

import com.solubat.qualite.dao.CauseRefusReclamationRepository;
import com.solubat.qualite.entity.donneDeBase.CauseRefusReclamation;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class CauseRefusReclamationImpl implements CauseRefusReclamationService {

    private final Long societe = 1L;
    private final Long account = 1L;
    private final String host = "192.168.111.25";

    @Autowired
    private CauseRefusReclamationRepository repository;

    @Override
    public Page<CauseRefusReclamation> findCauseRefusReclamation(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public Message saveCauseRefusReclamation(CauseRefusReclamation cause) {
        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        cause.setSociete(societe);
        cause.setCreatedDate(now);
        cause.setCreatedBy(account);
        cause.setCreatedHost(host);
        cause.setLastModifiedDate(now);
        cause.setLastModifiedBy(account);
        cause.setLastModifiedHost(host);

        boolean exists = repository.existsBySocieteAndCode(societe, cause.getCode());

        if (!exists) {
            repository.save(cause);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public Message updateCauseRefusReclamation(CauseRefusReclamation cause) {
        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        cause.setSociete(societe);
        cause.setLastModifiedDate(now);
        cause.setLastModifiedBy(account);
        cause.setLastModifiedHost(host);

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, cause.getCode(), cause.getId());

        if (!exists) {
            repository.save(cause);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<CauseRefusReclamation> listCauseRefusReclamation() {
        return repository.findBySociete(societe, PageRequest.of(0, Integer.MAX_VALUE)).getContent();
    }
}
