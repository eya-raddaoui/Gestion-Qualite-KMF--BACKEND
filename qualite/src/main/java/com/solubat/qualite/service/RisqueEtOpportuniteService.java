package com.solubat.qualite.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.solubat.qualite.entity.donneDeBase.RisqueEtOpportunite;
import com.solubat.qualite.web.message.Message;

public interface RisqueEtOpportuniteService {
	 Message save(RisqueEtOpportunite entity) throws Exception;

	    Message update(RisqueEtOpportunite entity) throws Exception;

	    List<RisqueEtOpportunite> list();

	    Page<RisqueEtOpportunite> pages(int page, int size);

	    void deleteById(Long id) throws Exception;
}
