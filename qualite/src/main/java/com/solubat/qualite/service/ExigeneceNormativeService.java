package com.solubat.qualite.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.solubat.qualite.entity.donneDeBase.ExigenceNormative;
import com.solubat.qualite.web.message.Message;

public interface ExigeneceNormativeService {
	    Message saveExigenceNormative(ExigenceNormative exigenceNormative) throws Exception;
	    Message updateExigenceNormative(ExigenceNormative exigenceNormative) throws Exception;
	    List<ExigenceNormative> listExigenceNormative();
	    Page<ExigenceNormative> findExigenceNormative(int page, int size);
	    void deleteById(Long id) throws Exception;
	}


