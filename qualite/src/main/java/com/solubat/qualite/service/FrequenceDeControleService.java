package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.FrequenceDeControle;
import com.solubat.qualite.web.message.Message;

public interface FrequenceDeControleService {

    Message save(FrequenceDeControle f)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    Message update(FrequenceDeControle f)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    List<FrequenceDeControle> list();

    Page<FrequenceDeControle> find(int page, int size);

    void deleteById(Long id) throws Exception;
}
