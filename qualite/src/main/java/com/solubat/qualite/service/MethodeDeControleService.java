package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.MethodeDeControle;
import com.solubat.qualite.web.message.Message;

public interface MethodeDeControleService {
    Message saveMethodeDeControle(MethodeDeControle m)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    Message updateMethodeDeControle(MethodeDeControle m)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    List<MethodeDeControle> listMethodeDeControle();

    Page<MethodeDeControle> findMethodeDeControle(int page, int size);

    void deleteById(Long id) throws Exception;
}
