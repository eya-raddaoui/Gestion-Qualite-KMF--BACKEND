package com.solubat.qualite.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.transaction.TransactionSystemException;

import com.solubat.qualite.entity.donneDeBase.TypeReunion;
import com.solubat.qualite.web.message.Message;

public interface TypeReunionService {

    Message saveTypeReunion(TypeReunion typeReunion) throws Exception, DataIntegrityViolationException, TransactionSystemException;

    Message updateTypeReunion(TypeReunion typeReunion) throws Exception, DataIntegrityViolationException, TransactionSystemException;

    List<TypeReunion> listTypeReunion();

    Page<TypeReunion> findTypeReunion(int page, int size);

    void deleteById(Long id) throws Exception;
}
