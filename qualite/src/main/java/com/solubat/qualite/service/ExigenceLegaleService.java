package com.solubat.qualite.service;

import com.solubat.qualite.web.message.Message;
import com.solubat.qualite.entity.donneDeBase.ExigenceLegale;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ExigenceLegaleService {

    Message save(ExigenceLegale exigence) throws Exception;

    Message update(ExigenceLegale exigence) throws Exception;

    List<ExigenceLegale> list();

    Page<ExigenceLegale> pages(int page, int size);

    void deleteById(Long id) throws Exception;
}
