package com.solubat.qualite.service;

import com.solubat.qualite.entity.donneDeBase.ElementEntreeSortieProcessus;
import com.solubat.qualite.web.message.Message;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ElementEntreeSortieProcessusService {

    Message save(ElementEntreeSortieProcessus entity) throws Exception;

    Message update(ElementEntreeSortieProcessus entity) throws Exception;

    List<ElementEntreeSortieProcessus> list();

    Page<ElementEntreeSortieProcessus> pages(int page, int size);

    void deleteById(Long id) throws Exception;
}
