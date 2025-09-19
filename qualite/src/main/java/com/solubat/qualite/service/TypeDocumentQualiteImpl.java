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

import com.solubat.qualite.dao.TypeDocumentQualiteRepository;
import com.solubat.qualite.entity.donneDeBase.TypeDocumentQualite;
import com.solubat.qualite.web.message.Message;

@Service
public class TypeDocumentQualiteImpl implements TypeDocumentQualiteService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    TypeDocumentQualiteRepository typeDocumentQualiteRepository;

    @Override
    public Message saveTypeDocumentQualite(TypeDocumentQualite typeDocumentQualite)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");

        Date date = Calendar.getInstance().getTime();

        typeDocumentQualite.setSociete(societe);
        typeDocumentQualite.setCreatedDate(date);
        typeDocumentQualite.setCreatedBy(account);
        typeDocumentQualite.setCreatedHost(hostName);
        typeDocumentQualite.setLastModifiedDate(date);
        typeDocumentQualite.setLastModifiedBy(account);
        typeDocumentQualite.setLastModifiedHost(hostName);

        boolean exists = typeDocumentQualiteRepository.existsBySocieteAndCode(societe, typeDocumentQualite.getCode());

        if (!exists) {
            typeDocumentQualiteRepository.save(typeDocumentQualite);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public Message updateTypeDocumentQualite(TypeDocumentQualite typeDocumentQualite)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");

        Date date = Calendar.getInstance().getTime();

        typeDocumentQualite.setSociete(societe);
        typeDocumentQualite.setLastModifiedDate(date);
        typeDocumentQualite.setLastModifiedBy(account);
        typeDocumentQualite.setLastModifiedHost(hostName);

        boolean exists = typeDocumentQualiteRepository.existsBySocieteAndCodeAndIdNot(
                societe,
                typeDocumentQualite.getCode(),
                typeDocumentQualite.getId()
        );

        if (!exists) {
            typeDocumentQualiteRepository.save(typeDocumentQualite);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public List<TypeDocumentQualite> listTypeDocumentQualite() {
        return typeDocumentQualiteRepository.findBySociete(societe);
    }

    @Override
    public Page<TypeDocumentQualite> findTypeDocumentQualite(int page, int size) {
        return typeDocumentQualiteRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        typeDocumentQualiteRepository.deleteById(id);
    }
}
