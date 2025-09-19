package com.solubat.qualite.dto.gestionDocument;

import java.util.List;

import com.solubat.qualite.entity.superCalss.Tracabilite;




public class WorkflowDto extends Tracabilite {

	 private Long id;
	    private String code;
	    private String libelle;
	    private List<DetailsWorkflowDto> details;
}
