package com.solubat.qualite.service;

import com.solubat.qualite.dao.TypeConstatRepository;
import com.solubat.qualite.entity.donneDeBase.TypeConstat;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class TypeConstaImpl implements TypeConstatService {

    @Autowired
    private TypeConstatRepository repository;

    private final Long societe = 1L;
    private final Long account = 1L;
    private final String host = "192.168.111.25";

    @Override
    public Message saveTypeConstat(TypeConstat typeConstat) {
        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        typeConstat.setSociete(societe);
        typeConstat.setCreatedDate(now);
        typeConstat.setCreatedBy(account);
        typeConstat.setCreatedHost(host);
        typeConstat.setLastModifiedDate(now);
        typeConstat.setLastModifiedBy(account);
        typeConstat.setLastModifiedHost(host);

        boolean exists = repository.existsBySocieteAndCode(societe, typeConstat.getCode());
        if (!exists) {
            repository.save(typeConstat);
        } else {
            response.setMessage("Le code existe déjà !");
        }
        return response;
    }

    @Override
    public Message updateTypeConstat(TypeConstat typeConstat) {
        Message response = new Message("true");
        Date now = Calendar.getInstance().getTime();

        TypeConstat existing = repository.findById(typeConstat.getId()).orElse(null);
        if (existing == null) {
            response.setMessage("L'objet n'existe plus en base !");
            return response;
        }

        // Mise à jour des champs (PAS DE SAVE DIRECT DU FRONT)
        existing.setCode(typeConstat.getCode());
        existing.setLibelle(typeConstat.getLibelle());
        existing.setSpecification(typeConstat.getSpecification());
        existing.setLastModifiedDate(now);
        existing.setLastModifiedBy(account);
        existing.setLastModifiedHost(host);
        existing.setSociete(societe); // Assure que la société soit toujours bonne

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, typeConstat.getCode(), typeConstat.getId());
        if (!exists) {
            repository.save(existing);
        } else {
            response.setMessage("Le code existe déjà !");
        }
        return response;
    }

    @Override
    public Page<TypeConstat> findTypeConstat(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<TypeConstat> listTypeConstatsList() {
        return repository.findBySociete(societe, PageRequest.of(0, Integer.MAX_VALUE)).getContent();
    }
}
