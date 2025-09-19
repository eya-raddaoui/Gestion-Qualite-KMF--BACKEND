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

import com.solubat.qualite.dao.TypePlanDactionRepository;
import com.solubat.qualite.entity.donneDeBase.TypePlanDaction;
import com.solubat.qualite.web.message.Message;

@Service
public class TypePlanDactionImpl implements TypePlanDactionService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    TypePlanDactionRepository typePlanDactionRepository;

    @Override
    public Message saveTypePlanDaction(TypePlanDaction typePlanDaction)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        typePlanDaction.setSociete(societe);
        typePlanDaction.setCreatedDate(date);
        typePlanDaction.setCreatedBy(account);
        typePlanDaction.setCreatedHost(hostName);
        typePlanDaction.setLastModifiedDate(date);
        typePlanDaction.setLastModifiedBy(account);
        typePlanDaction.setLastModifiedHost(hostName);

        boolean exists = typePlanDactionRepository.existsBySocieteAndCode(societe, typePlanDaction.getCode());

        if (!exists) {
            typePlanDactionRepository.save(typePlanDaction);
        } else {
            response.setMessage("Le code existe déjà !");
        }

        return response;
    }

    @Override
    public Message updateTypePlanDaction(TypePlanDaction typePlanDaction)
            throws Exception, DataIntegrityViolationException, TransactionSystemException {

        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        typePlanDaction.setSociete(societe);
        typePlanDaction.setLastModifiedDate(date);
        typePlanDaction.setLastModifiedBy(account);
        typePlanDaction.setLastModifiedHost(hostName);

        boolean exists = typePlanDactionRepository.existsBySocieteAndCodeAndIdNot(
                societe,
                typePlanDaction.getCode(),
                typePlanDaction.getId()
        );

        if (!exists) {
            typePlanDactionRepository.save(typePlanDaction);
        } else {
            response.setMessage("Le code existe déjà !");
        }

        return response;
    }

    @Override
    public List<TypePlanDaction> listTypePlanDaction() {
        return typePlanDactionRepository.findBySociete(societe);
    }

    @Override
    public Page<TypePlanDaction> findTypePlanDaction(int page, int size) {
        return typePlanDactionRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        typePlanDactionRepository.deleteById(id);
    }
}
