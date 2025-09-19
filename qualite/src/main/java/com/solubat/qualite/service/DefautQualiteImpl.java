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

import com.solubat.qualite.dao.DefautQualiteRepository;
import com.solubat.qualite.entity.donneDeBase.DefautQualite;
import com.solubat.qualite.web.message.Message;

@Service
public class DefautQualiteImpl implements DefautQualiteService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    private DefautQualiteRepository defautQualiteRepository;

    @Override
    public Message saveDefautQualite(DefautQualite defautQualite)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        defautQualite.setSociete(societe);
        defautQualite.setCreatedDate(now);
        defautQualite.setCreatedBy(account);
        defautQualite.setCreatedHost(hostName);
        defautQualite.setLastModifiedDate(now);
        defautQualite.setLastModifiedBy(account);
        defautQualite.setLastModifiedHost(hostName);

        boolean exists = defautQualiteRepository.existsBySocieteAndCode(societe, defautQualite.getCode());

        if (!exists) {
            defautQualiteRepository.save(defautQualite);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public Message updateDefautQualite(DefautQualite defautQualite)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        defautQualite.setSociete(societe);
        defautQualite.setLastModifiedDate(now);
        defautQualite.setLastModifiedBy(account);
        defautQualite.setLastModifiedHost(hostName);

        boolean exists = defautQualiteRepository.existsBySocieteAndCodeAndIdNot(societe, defautQualite.getCode(), defautQualite.getId());

        if (!exists) {
            defautQualiteRepository.save(defautQualite);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public List<DefautQualite> listDefautQualite() {
        return defautQualiteRepository.findBySociete(societe);
    }

    @Override
    public Page<DefautQualite> findDefautQualite(int page, int size) {
        return defautQualiteRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        defautQualiteRepository.deleteById(id);
    }
}
