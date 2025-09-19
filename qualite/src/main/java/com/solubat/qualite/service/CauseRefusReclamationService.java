package com.solubat.qualite.service;

import com.solubat.qualite.entity.donneDeBase.CauseRefusReclamation;
import com.solubat.qualite.web.message.Message;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CauseRefusReclamationService {
    Message saveCauseRefusReclamation(CauseRefusReclamation cause);
    Message updateCauseRefusReclamation(CauseRefusReclamation cause);
    Page<CauseRefusReclamation> findCauseRefusReclamation(int page, int size);
    void deleteById(Long id);
    List<CauseRefusReclamation> listCauseRefusReclamation();
}
