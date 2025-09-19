package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.TypePlanDaction;
import com.solubat.qualite.web.message.Message;

public interface TypePlanDactionService {
    Message saveTypePlanDaction(TypePlanDaction typePlanDaction)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    Message updateTypePlanDaction(TypePlanDaction typePlanDaction)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    List<TypePlanDaction> listTypePlanDaction();

    Page<TypePlanDaction> findTypePlanDaction(int page, int size);

    void deleteById(Long id) throws Exception;
}
