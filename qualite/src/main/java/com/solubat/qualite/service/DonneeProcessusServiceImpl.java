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

import com.solubat.qualite.dao.DonneeProcessusRepository;
import com.solubat.qualite.entity.donneDeBase.DonneeProcessus;
import com.solubat.qualite.web.message.Message;

@Service
public class DonneeProcessusServiceImpl implements DonneeProcessusService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    private DonneeProcessusRepository donneeProcessusRepository;

    @Override
    public Message saveDonneeProcessus(DonneeProcessus dp)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        dp.setSociete(societe);
        dp.setCreatedDate(date);
        dp.setCreatedBy(account);
        dp.setCreatedHost(hostName);
        dp.setLastModifiedDate(date);
        dp.setLastModifiedBy(account);
        dp.setLastModifiedHost(hostName);

        boolean exists = donneeProcessusRepository.existsBySocieteAndCode(societe, dp.getCode());

        if (!exists)
            donneeProcessusRepository.save(dp);
        else
            response.setMessage("Le code existe déjà !");

        return response;
    }

    @Override
    public Message updateDonneeProcessus(DonneeProcessus dp)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        dp.setSociete(societe);
        dp.setLastModifiedDate(date);
        dp.setLastModifiedBy(account);
        dp.setLastModifiedHost(hostName);

        boolean exists = donneeProcessusRepository.existsBySocieteAndCodeAndIdNot(societe, dp.getCode(), dp.getId());

        if (!exists)
            donneeProcessusRepository.save(dp);
        else
            response.setMessage("Le code existe déjà !");

        return response;
    }

    @Override
    public List<DonneeProcessus> listDonneeProcessus() {
        return donneeProcessusRepository.findBySociete(societe);
    }

    @Override
    public Page<DonneeProcessus> findDonneeProcessus(int page, int size) {
        return donneeProcessusRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        donneeProcessusRepository.deleteById(id);
    }
}
