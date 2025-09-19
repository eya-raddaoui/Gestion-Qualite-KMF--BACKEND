package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.DonneeProcessus;
import com.solubat.qualite.web.message.Message;

public interface DonneeProcessusService {

    Message saveDonneeProcessus(DonneeProcessus donneeProcessus)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    Message updateDonneeProcessus(DonneeProcessus donneeProcessus)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    List<DonneeProcessus> listDonneeProcessus();

    Page<DonneeProcessus> findDonneeProcessus(int page, int size);

    void deleteById(Long id) throws Exception;
}
