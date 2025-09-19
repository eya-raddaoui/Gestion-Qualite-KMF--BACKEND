package com.solubat.qualite.service;

import com.solubat.qualite.entity.donneDeBase.PartieInteresseQualite;
import com.solubat.qualite.web.message.Message;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PartieInteresseQualiteService {

    Message save(PartieInteresseQualite entity) throws Exception;

    Message update(PartieInteresseQualite entity) throws Exception;

    List<PartieInteresseQualite> list();

    Page<PartieInteresseQualite> pages(int page, int size);

    void deleteById(Long id) throws Exception;
}
