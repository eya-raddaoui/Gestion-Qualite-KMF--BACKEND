package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.DomaineInspection;
import com.solubat.qualite.web.message.Message;

public interface DomaineInspectionService {

    Message saveDomaineInspection(DomaineInspection domaineInspection)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    Message updateDomaineInspection(DomaineInspection domaineInspection)
        throws Exception, DataIntegrityViolationException, TransactionSystemException;

    List<DomaineInspection> listDomaineInspection();

    Page<DomaineInspection> findDomaineInspection(int page, int size);

    void deleteById(Long id) ;
}
