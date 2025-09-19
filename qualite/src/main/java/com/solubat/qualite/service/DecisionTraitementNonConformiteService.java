package com.solubat.qualite.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.solubat.qualite.entity.donneDeBase.DecisionTraitementNonConformite;
import com.solubat.qualite.web.message.Message;

public interface DecisionTraitementNonConformiteService {
	 Page<DecisionTraitementNonConformite> findAll(int page, int size);
	    Message save(DecisionTraitementNonConformite decision);
	    Message update(DecisionTraitementNonConformite decision);
	    void delete(Long id);
	    List<DecisionTraitementNonConformite> findAll();
}
