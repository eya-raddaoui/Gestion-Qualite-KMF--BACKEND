package com.solubat.qualite.service;

import com.solubat.qualite.entity.donneDeBase.IntervenantProcessus;
import com.solubat.qualite.web.message.Message;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IntervenantProcessusService {

    Message save(IntervenantProcessus ip) throws Exception;

    Message update(IntervenantProcessus ip) throws Exception;

    List<IntervenantProcessus> list();

    Page<IntervenantProcessus> pages(int page, int size);

    void deleteById(Long id) throws Exception;
}
