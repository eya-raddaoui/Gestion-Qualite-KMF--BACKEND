package com.solubat.qualite.dto.gestionDocument;


import com.solubat.qualite.entity.mangement.entity.WorkflowDetails;
import com.solubat.qualite.entity.superCalss.TracabiliteSubClass;

public class DetailsWorkflowDto extends TracabiliteSubClass {
	private Long id;
    private int ordre;
    private int tempsExecution;
    private TacheDto tache;


	
public DetailsWorkflowDto(Long id, int ordre, int tempsExecution,  TacheDto tache) {
	 this.id = id;
     this.ordre = ordre;
     this.tempsExecution = tempsExecution;
  
     this.tache = tache;
}

	/*public static DetailsWorkflowDto toDto(WorkflowDetails entity) {
        return new DetailsWorkflowDto(entity.getId(), entity.getOrdre(),entity.getTempsExecution(), entity.getWorkflow(), entity.getTache());
    }*/
	
	
	/*public DetailsWorkflowDto(Long id, String ordre, int tempsExecution, Long tacheId, String tacheCode, String tacheLibelle) {
	    this.id = id;
	    this.ordre = ordre;
	    this.tempsExecution = tempsExecution;
	    
	    if (tacheId != null && tacheCode != null && tacheLibelle != null) {
	        TacheDto tacheDto = new TacheDto(tacheId, tacheCode, tacheLibelle);
	        this.tache = TacheDocument.toEntity(tacheDto);
	    } else {
	        this.tache = null;
	    }
	}*/
	
	
	/* public static DetailsWorkflowDto toDto(WorkflowDetails entity) {
	        TacheDto tacheDto = null;
	        if (entity.getTache() != null) {
	            tacheDto = new TacheDto(entity.getTache().getId(), entity.getTache().getCode(), entity.getTache().getLibelle());
	        }
	        return new DetailsWorkflowDto(
	        	    entity.getId(),
	        	    entity.getOrdre(),
	        	    entity.getTempsExecution(),
	        	    null, tacheDto
	        	);
	 }*/
	 
	 public DetailsWorkflowDto(Long id, int ordre, int tempsExecution, Long tacheId, String tacheCode, String tacheLibelle) {
		    this.id = id;
		    this.ordre = ordre;
		    this.tempsExecution = tempsExecution;

		    if (tacheId != null && tacheCode != null && tacheLibelle != null) {
		        //TacheDto tacheDto = new TacheDto(tacheId, tacheCode, tacheLibelle);
		        //this.tache = tacheDto;
		    } else {
		      //  this.tache = null;
		    }
		}

}
