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

import com.solubat.qualite.dao.DomaineInspectionRepository;
import com.solubat.qualite.entity.donneDeBase.DomaineInspection;
import com.solubat.qualite.web.message.Message;

@Service
public class DomaineInspectionImpl implements DomaineInspectionService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    DomaineInspectionRepository domaineInspectionRepository;

    @Override
    public Message saveDomaineInspection(DomaineInspection domaineInspection)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        domaineInspection.setSociete(societe);
        domaineInspection.setCreatedDate(date);
        domaineInspection.setCreatedBy(account);
        domaineInspection.setCreatedHost(hostName);
        domaineInspection.setLastModifiedDate(date);
        domaineInspection.setLastModifiedBy(account);
        domaineInspection.setLastModifiedHost(hostName);

        boolean exists = domaineInspectionRepository.existsBySocieteAndCode(societe, domaineInspection.getCode());

        if (!exists)
            domaineInspectionRepository.save(domaineInspection);
        else
            response.setMessage("Le code existe déjà !");

        return response;
    }

    @Override
    public Message updateDomaineInspection(DomaineInspection domaineInspection)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        domaineInspection.setSociete(societe);
        domaineInspection.setLastModifiedDate(date);
        domaineInspection.setLastModifiedBy(account);
        domaineInspection.setLastModifiedHost(hostName);

        boolean exists = domaineInspectionRepository.existsBySocieteAndCodeAndIdNot(
                societe, domaineInspection.getCode(), domaineInspection.getId());

        if (!exists)
            domaineInspectionRepository.save(domaineInspection);
        else
            response.setMessage("Le code existe déjà !");

        return response;
    }

    @Override
    public List<DomaineInspection> listDomaineInspection() {
        return domaineInspectionRepository.findBySociete(societe);
    }

    @Override
    public Page<DomaineInspection> findDomaineInspection(int page, int size) {
        return domaineInspectionRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) {
        domaineInspectionRepository.deleteById(id);
    }
}
