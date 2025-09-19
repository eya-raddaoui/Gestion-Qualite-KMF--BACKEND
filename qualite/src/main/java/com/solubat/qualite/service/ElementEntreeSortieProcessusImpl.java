package com.solubat.qualite.service;

import com.solubat.qualite.dao.ElementEntreeSortieProcessusRepository;
import com.solubat.qualite.entity.donneDeBase.ElementEntreeSortieProcessus;
import com.solubat.qualite.web.message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class ElementEntreeSortieProcessusImpl implements ElementEntreeSortieProcessusService {

    private final Long account = 1L;
    private final Long societe = 1L;
    private final String hostName = "192.168.111.25";

    @Autowired
    private ElementEntreeSortieProcessusRepository repository;

    @Override
    public Message save(ElementEntreeSortieProcessus element) throws Exception {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        element.setSociete(societe);
        element.setCreatedDate(date);
        element.setCreatedBy(account);
        element.setCreatedHost(hostName);
        element.setLastModifiedDate(date);
        element.setLastModifiedBy(account);
        element.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCode(societe, element.getCode());
        if (!exists) {
            repository.save(element);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public Message update(ElementEntreeSortieProcessus element) throws Exception {
        Message response = new Message("true");
        Date date = Calendar.getInstance().getTime();

        element.setSociete(societe);
        element.setLastModifiedDate(date);
        element.setLastModifiedBy(account);
        element.setLastModifiedHost(hostName);

        boolean exists = repository.existsBySocieteAndCodeAndIdNot(societe, element.getCode(), element.getId());
        if (!exists) {
            repository.save(element);
        } else {
            response.setMessage("Le code existe déjà!");
        }

        return response;
    }

    @Override
    public List<ElementEntreeSortieProcessus> list() {
        return repository.findBySociete(societe);
    }

    @Override
    public Page<ElementEntreeSortieProcessus> pages(int page, int size) {
        return repository.findBySociete(societe, PageRequest.of(page, size));
    }

    @Override
    public void deleteById(Long id) throws Exception {
        repository.deleteById(id);
    }
}
