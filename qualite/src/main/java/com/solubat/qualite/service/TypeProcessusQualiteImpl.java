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

import com.solubat.qualite.dao.TypeProcessusRepository;
import com.solubat.qualite.entity.donneDeBase.TypeProcessusQualite;
import com.solubat.qualite.web.message.Message;

@Service
public class TypeProcessusQualiteImpl implements TypeProcessusService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    private TypeProcessusRepository typeProcessusRepository;

    @Override
    public Message saveTypeProcessusQualite(TypeProcessusQualite typeProcessus) {
        Message response = new Message("true");
        try {
            Date date = Calendar.getInstance().getTime();
            typeProcessus.setSociete(societe);
            typeProcessus.setCreatedDate(date);
            typeProcessus.setCreatedBy(account);
            typeProcessus.setCreatedHost(hostName);
            typeProcessus.setLastModifiedDate(date);
            typeProcessus.setLastModifiedBy(account);
            typeProcessus.setLastModifiedHost(hostName);

            boolean exists = typeProcessusRepository.existsBySocieteAndCode(societe, typeProcessus.getCode());

            if (!exists) {
                typeProcessusRepository.save(typeProcessus);
            } else {
                response.setMessage("Le code existe déjà !");
            }
        } catch (DataIntegrityViolationException | TransactionSystemException e) {
            response.setMessage("Erreur d'intégrité ou de validation : " + e.getMessage());
        } catch (Exception e) {
            response.setMessage("Erreur inconnue : " + e.getMessage());
        }

        return response;
    }

    @Override
    public Message updateTypeProcessusQualite(TypeProcessusQualite typeProcessus) {
        Message response = new Message("true");
        try {
            Date date = Calendar.getInstance().getTime();
            typeProcessus.setSociete(societe);
            typeProcessus.setLastModifiedDate(date);
            typeProcessus.setLastModifiedBy(account);
            typeProcessus.setLastModifiedHost(hostName);

            boolean exists = typeProcessusRepository.existsBySocieteAndCodeAndIdNot(
                    societe, typeProcessus.getCode(), typeProcessus.getId());

            if (!exists) {
                typeProcessusRepository.save(typeProcessus);
            } else {
                response.setMessage("Le code existe déjà !");
            }
        } catch (DataIntegrityViolationException | TransactionSystemException e) {
            response.setMessage("Erreur d'intégrité ou de validation : " + e.getMessage());
        } catch (Exception e) {
            response.setMessage("Erreur inconnue : " + e.getMessage());
        }

        return response;
    }

    @Override
    public List<TypeProcessusQualite> listTypeProcessusQualite() {
        return typeProcessusRepository.findBySociete(societe);
    }

    @Override
    public Page<TypeProcessusQualite> findTypeProcessusQualite(int page, int size) {
        return typeProcessusRepository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) {
        typeProcessusRepository.deleteById(id);
    }
}
