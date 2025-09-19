package com.solubat.qualite.service;

import com.solubat.qualite.entity.donneDeBase.TypeConstat;
import com.solubat.qualite.web.message.Message;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TypeConstatService {
    Message saveTypeConstat(TypeConstat typeConstat);
    Message updateTypeConstat(TypeConstat typeConstat);
    Page<TypeConstat> findTypeConstat(int page, int size);
    void deleteById(Long id);
    List<TypeConstat> listTypeConstatsList();
}
