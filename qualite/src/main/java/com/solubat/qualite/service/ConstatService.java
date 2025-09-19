package com.solubat.qualite.service;

import com.solubat.qualite.entity.donneDeBase.Constat;
import com.solubat.qualite.web.message.Message;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ConstatService {
	Message saveConstat(Constat constat);
	Message updateConstat(Constat constat);
	void deleteById(Long id);
	Page<Constat> findPages(int page, int size);
	List<Constat> listAllConstats();



}
