package com.solubat.qualite.service;

import com.solubat.qualite.dao.ConstatRepository;
import com.solubat.qualite.entity.donneDeBase.Constat;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionSystemException;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class ConstatImpl implements ConstatService {

    private final Long societe = 1L;
    private final Long account = 1L;
    private final String host = "192.168.111.25";

    @Autowired
    private ConstatRepository repository;

    @Override
    public Message saveConstat(Constat constat) throws DataIntegrityViolationException, TransactionSystemException {
        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        constat.setSociete(societe);
        constat.setCreatedDate(now);
        constat.setCreatedBy(account);
        constat.setCreatedHost(host);
        constat.setLastModifiedDate(now);
        constat.setLastModifiedBy(account);
        constat.setLastModifiedHost(host);

        boolean exists = repository.existsBySocieteAndCode(societe, constat.getCode());

        if (!exists) {
            repository.save(constat);
        } else {
            response.setMessage("Le code existe déjà !");
        }

        return response;
    }

    @Override
    public Message updateConstat(Constat constat) {
        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        constat.setSociete(societe);
        constat.setLastModifiedDate(now);
        constat.setLastModifiedBy(account);
        constat.setLastModifiedHost(host);

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, constat.getCode(), constat.getId());

        if (!exists) {
            repository.save(constat);
        } else {
            response.setMessage("Le code existe déjà !");
        }

        return response;
    }

    @Override
    public Page<Constat> findPages(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Constat> listAllConstats() {
        return repository.findBySociete(societe, PageRequest.of(0, Integer.MAX_VALUE)).getContent();
    }
}
