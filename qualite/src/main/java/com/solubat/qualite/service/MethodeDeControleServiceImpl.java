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

import com.solubat.qualite.dao.MethodeDeControleRepository;
import com.solubat.qualite.entity.donneDeBase.MethodeDeControle;
import com.solubat.qualite.web.message.Message;

@Service
public class MethodeDeControleServiceImpl implements MethodeDeControleService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    MethodeDeControleRepository methodeDeControleRepository;

    @Override
    public Message saveMethodeDeControle(MethodeDeControle m)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        m.setSociete(societe);
        m.setCreatedDate(date);
        m.setCreatedBy(account);
        m.setCreatedHost(hostName);
        m.setLastModifiedDate(date);
        m.setLastModifiedBy(account);
        m.setLastModifiedHost(hostName);

        boolean exists = methodeDeControleRepository.existsBySocieteAndCode(societe, m.getCode());
        if (!exists)
            methodeDeControleRepository.save(m);
        else
            response.setMessage("Le code existe déjà !");

        return response;
    }

    @Override
    public Message updateMethodeDeControle(MethodeDeControle m)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        m.setSociete(societe);
        m.setLastModifiedDate(date);
        m.setLastModifiedBy(account);
        m.setLastModifiedHost(hostName);

        boolean exists = methodeDeControleRepository.existsBySocieteAndCodeAndIdNot(societe, m.getCode(), m.getId());

        if (!exists)
            methodeDeControleRepository.save(m);
        else
            response.setMessage("Le code existe déjà !");

        return response;
    }

    @Override
    public List<MethodeDeControle> listMethodeDeControle() {
        return methodeDeControleRepository.findBySociete(societe);
    }

    @Override
    public Page<MethodeDeControle> findMethodeDeControle(int page, int size) {
        return methodeDeControleRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        methodeDeControleRepository.deleteById(id);
    }
}
