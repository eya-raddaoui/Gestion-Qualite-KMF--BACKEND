package com.solubat.qualite.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.solubat.qualite.entity.donneDeBase.TypeProcessusQualite;
import com.solubat.qualite.web.message.Message;

public interface TypeProcessusService {

	Message saveTypeProcessusQualite(TypeProcessusQualite typeProcessus);
	Message updateTypeProcessusQualite(TypeProcessusQualite typeProcessus);
	List<TypeProcessusQualite> listTypeProcessusQualite();
	Page<TypeProcessusQualite> findTypeProcessusQualite(int page, int size);
	void deleteById(Long id);
}
