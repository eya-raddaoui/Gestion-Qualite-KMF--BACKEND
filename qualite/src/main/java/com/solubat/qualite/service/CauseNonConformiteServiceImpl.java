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

import com.solubat.qualite.dao.CauseNonConformiteRepository;
import com.solubat.qualite.entity.donneDeBase.CauseNonConformite;
import com.solubat.qualite.web.message.Message;

@Service
public class CauseNonConformiteServiceImpl implements CauseNonConformiteService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    private CauseNonConformiteRepository causeNonConformiteRepository;

    @Override
    public Message save(CauseNonConformite cause)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        cause.setSociete(societe);
        cause.setCreatedDate(now);
        cause.setCreatedBy(account);
        cause.setCreatedHost(hostName);
        cause.setLastModifiedDate(now);
        cause.setLastModifiedBy(account);
        cause.setLastModifiedHost(hostName);

        boolean exists = causeNonConformiteRepository.existsBySocieteAndCode(societe, cause.getCode());

        if (!exists) {
            causeNonConformiteRepository.save(cause);
        } else {
            response.setMessage("Le code existe déjà!");
        }
        return response;
    }

    @Override
    public Message update(CauseNonConformite cause)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        cause.setSociete(societe);
        cause.setLastModifiedDate(now);
        cause.setLastModifiedBy(account);
        cause.setLastModifiedHost(hostName);

        boolean exists = causeNonConformiteRepository.existsBySocieteAndCodeAndIdNot(societe, cause.getCode(), cause.getId());

        if (!exists) {
            causeNonConformiteRepository.save(cause);
        } else {
            response.setMessage("Le code existe déjà!");
        }
        return response;
    }

    @Override
    public List<CauseNonConformite> list() {
        return causeNonConformiteRepository.findBySociete(societe);
    }

    @Override
    public Page<CauseNonConformite> find(int page, int size) {
        return causeNonConformiteRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        causeNonConformiteRepository.deleteById(id);
    }
}
