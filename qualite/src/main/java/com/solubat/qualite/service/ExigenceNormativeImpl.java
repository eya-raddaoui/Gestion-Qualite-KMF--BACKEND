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

import com.solubat.qualite.dao.ExigenceNormativeRepository;
import com.solubat.qualite.entity.donneDeBase.ExigenceNormative;
import com.solubat.qualite.web.message.Message;

@Service
public class ExigenceNormativeImpl implements ExigeneceNormativeService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    ExigenceNormativeRepository exigenceNormativeRepository;

    @Override
    public Message saveExigenceNormative(ExigenceNormative exigenceNormative)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");

        Date date = Calendar.getInstance().getTime();

        exigenceNormative.setSociete(societe);
        exigenceNormative.setCreatedDate(date);
        exigenceNormative.setCreatedBy(account);
        exigenceNormative.setCreatedHost(hostName);
        exigenceNormative.setLastModifiedDate(date);
        exigenceNormative.setLastModifiedBy(account);
        exigenceNormative.setLastModifiedHost(hostName);

        boolean exists = exigenceNormativeRepository.existsBySocieteAndCode(societe, exigenceNormative.getCode());

        if (!exists) {
            exigenceNormativeRepository.save(exigenceNormative);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public Message updateExigenceNormative(ExigenceNormative exigenceNormative)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");

        Date date = Calendar.getInstance().getTime();

        exigenceNormative.setSociete(societe);
        exigenceNormative.setLastModifiedDate(date);
        exigenceNormative.setLastModifiedBy(account);
        exigenceNormative.setLastModifiedHost(hostName);

        boolean exists = exigenceNormativeRepository.existsBySocieteAndCodeAndIdNot(
                societe,
                exigenceNormative.getCode(),
                exigenceNormative.getId()
        );

        if (!exists) {
            exigenceNormativeRepository.save(exigenceNormative);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public List<ExigenceNormative> listExigenceNormative() {
        return exigenceNormativeRepository.findBySociete(societe);
    }

    @Override
    public Page<ExigenceNormative> findExigenceNormative(int page, int size) {
        return exigenceNormativeRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        exigenceNormativeRepository.deleteById(id);
    }
}
