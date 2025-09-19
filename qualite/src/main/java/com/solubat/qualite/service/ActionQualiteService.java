package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.ActionQualite;
import com.solubat.qualite.web.message.Message;

public interface ActionQualiteService {

    Message saveActionQualite(ActionQualite actionQualite)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    Message updateActionQualite(ActionQualite actionQualite)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    List<ActionQualite> listActionQualite();

    Page<ActionQualite> findActionQualite(int page, int size);

    void deleteById(Long id) throws Exception;
}
