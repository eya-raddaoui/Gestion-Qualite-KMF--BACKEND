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

import com.solubat.qualite.dao.ActionQualiteRepository;
import com.solubat.qualite.entity.donneDeBase.ActionQualite;
import com.solubat.qualite.web.message.Message;

@Service
public class ActionQualiteServiceImpl implements ActionQualiteService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    ActionQualiteRepository actionQualiteRepository;

    @Override
    public Message saveActionQualite(ActionQualite actionQualite)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        actionQualite.setSociete(societe);
        actionQualite.setCreatedDate(date);
        actionQualite.setCreatedBy(account);
        actionQualite.setCreatedHost(hostName);
        actionQualite.setLastModifiedDate(date);
        actionQualite.setLastModifiedBy(account);
        actionQualite.setLastModifiedHost(hostName);

        boolean exists = actionQualiteRepository.existsBySocieteAndCode(societe, actionQualite.getCode());

        if (!exists)
            actionQualiteRepository.save(actionQualite);
        else
            response.setMessage("Le code existe déjà !");

        return response;
    }

    @Override
    public Message updateActionQualite(ActionQualite actionQualite)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        actionQualite.setSociete(societe);
        actionQualite.setLastModifiedDate(date);
        actionQualite.setLastModifiedBy(account);
        actionQualite.setLastModifiedHost(hostName);

        boolean exists = actionQualiteRepository.existsBySocieteAndCodeAndIdNot(
                societe, actionQualite.getCode(), actionQualite.getId());

        if (!exists)
            actionQualiteRepository.save(actionQualite);
        else
            response.setMessage("Le code existe déjà !");

        return response;
    }

    @Override
    public List<ActionQualite> listActionQualite() {
        return actionQualiteRepository.findBySociete(societe);
    }

    @Override
    public Page<ActionQualite> findActionQualite(int page, int size) {
        return actionQualiteRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        actionQualiteRepository.deleteById(id);
    }
}
