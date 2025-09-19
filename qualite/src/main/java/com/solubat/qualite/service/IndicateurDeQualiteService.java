package com.solubat.qualite.service;

import com.solubat.qualite.entity.donneDeBase.IndicateurDeQualite;
import com.solubat.qualite.web.message.Message;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IndicateurDeQualiteService {

    Message save(IndicateurDeQualite indicateur) throws Exception;

    Message update(IndicateurDeQualite indicateur) throws Exception;

    List<IndicateurDeQualite> list();

    Page<IndicateurDeQualite> pages(int page, int size);

    void deleteById(Long id) throws Exception;
}
