package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.CauseNonConformite;
import com.solubat.qualite.web.message.Message;

public interface CauseNonConformiteService {
    Message save(CauseNonConformite cause)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    Message update(CauseNonConformite cause)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    List<CauseNonConformite> list();

    Page<CauseNonConformite> find(int page, int size);

    void deleteById(Long id) throws Exception;
}
