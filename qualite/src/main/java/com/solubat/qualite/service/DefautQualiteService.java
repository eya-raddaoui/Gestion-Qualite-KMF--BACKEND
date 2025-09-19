package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.DefautQualite;
import com.solubat.qualite.web.message.Message;

public interface DefautQualiteService {

    Message saveDefautQualite(DefautQualite defautQualite) throws Exception, DataIntegrityViolationException, TransactionSystemException;

    Message updateDefautQualite(DefautQualite defautQualite) throws Exception, DataIntegrityViolationException, TransactionSystemException;

    List<DefautQualite> listDefautQualite();

    Page<DefautQualite> findDefautQualite(int page, int size);

    void deleteById(Long id) throws Exception;
}
