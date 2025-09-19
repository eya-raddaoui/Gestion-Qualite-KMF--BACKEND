package com.solubat.qualite.entity.mangement.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Set;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.solubat.qualite.entity.donneDeBase.DocumentQualite;
import com.solubat.qualite.entity.donneDeBase.IntervenantProcessus;
import com.solubat.qualite.entity.donneDeBase.ResourcesProcessus;
import com.solubat.qualite.entity.donneDeBase.TypeProcessusQualite;
import com.solubat.qualite.entity.donneDeBase.VersionDocument;
import com.solubat.qualite.entity.superCalss.Tracabilite;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(uniqueConstraints=@UniqueConstraint(name="uni_code_document_qualite", columnNames={"versionDocument", "societe"}))
public class DocumentSMQ extends Tracabilite implements Serializable {
   

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "document_smq_seq")
    @SequenceGenerator(name = "document_smq_seq", sequenceName = "document_smq_seq", allocationSize = 1)
    private Long id;
    
    @Transient
    private DocumentQualite document;
    
    
    
    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = " version_id", foreignKey = @ForeignKey(name = "fk_ version_document"))
    private VersionDocument versionDocument;
    
    @Transient
    private TypeProcessusQualite typeprocessus ;
    
    @Transient
    private Long idTypeProcessus;
    @Transient
    private String codeTypeProcessus;
    @Transient
    private String libelleTypeProcessus;
    
    
    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "documentsmq_id", foreignKey = @ForeignKey(name = "fk_documentsmq_ressource"))
    private ResourcesProcessus processus;
    
    
    @OnDelete(action = OnDeleteAction.CASCADE)
	@OneToMany(mappedBy = "documentSMQ",fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	@OrderBy("ordre ASC") 
    private Set<WorkflowDetails> details ;
    
    @Transient
    private Long idDocument;
    @Transient
    private String codeDocument;
    @Transient
    private String libelleDocument;
    @Transient
    private String typeDocument;
    @Transient
    private String specificationsDocument;
    
   

    public DocumentSMQ(Date createdDate, Long createdBy, String createdHost,
            Date lastModifiedDate, Long lastModifiedBy, String lastModifiedHost,
            Long id,
            Long idDocument, String codeDocument, String libelleDocument,String typeDocument, String specificationsDocument,
            Long idversion, String version, Date dateVersion, String nomDocument,
            Long idProcessus, String codeProcessus, String libelleProcessus,
            Long idTypeProcessus,String codeTypeProcessus,String libelleTypeProcessus) {
    	super(createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
			this.id = id;
			
			this.idDocument = idDocument;
			this.codeDocument = codeDocument;
			this.libelleDocument = libelleDocument;
			this.specificationsDocument = specificationsDocument;
			
			this.typeDocument =typeDocument;
			
			this.versionDocument = new VersionDocument();
			this.versionDocument.setId(idversion);
			this.versionDocument.setVersion(version);
			this.versionDocument.setDateVersion(dateVersion);
			this.versionDocument.setNomDoc(nomDocument);
			
			// optional: don't try to set versionDocument.document here since we didn't pass a DocumentQualite instance
			
			this.processus = new ResourcesProcessus();
			this.processus.setId(idProcessus);
			this.processus.setCode(codeProcessus);
			this.processus.setLibelle(libelleProcessus);
			
			
			this.idTypeProcessus = idTypeProcessus;
			this.codeTypeProcessus = codeTypeProcessus;
			this.libelleTypeProcessus = libelleTypeProcessus;
}

    
    

    
   


	public DocumentSMQ() {
		super();
		// TODO Auto-generated constructor stub
	}




	public Set<WorkflowDetails> getDetails() {
		return details;
	}




	public void setDetails(Set<WorkflowDetails> details) {
		this.details = details;
	}




	public Long getIdDocument() {
		return idDocument;
	}




	public void setIdDocument(Long idDocument) {
		this.idDocument = idDocument;
	}




	public String getCodeDocument() {
		return codeDocument;
	}




	public void setCodeDocument(String codeDocument) {
		this.codeDocument = codeDocument;
	}




	public String getLibelleDocument() {
		return libelleDocument;
	}




	public void setLibelleDocument(String libelleDocument) {
		this.libelleDocument = libelleDocument;
	}




	public String getSpecificationsDocument() {
		return specificationsDocument;
	}




	public void setSpecificationsDocument(String specificationsDocument) {
		this.specificationsDocument = specificationsDocument;
	}




	public Long getId() {
		return id;
	}




	public void setId(Long id) {
		this.id = id;
	}




	public DocumentQualite getDocument() {
		return document;
	}




	public void setDocument(DocumentQualite document) {
		this.document = document;
	}




	public VersionDocument getVersionDocument() {
		return versionDocument;
	}




	public void setVersionDocument(VersionDocument versionDocument) {
		this.versionDocument = versionDocument;
	}




	public ResourcesProcessus getProcessus() {
		return processus;
	}




	public void setProcessus(ResourcesProcessus processus) {
		this.processus = processus;
	}




	public String getTypeDocument() {
		return typeDocument;
	}




	public void setTypeDocument(String typeDocument) {
		this.typeDocument = typeDocument;
	}








	public TypeProcessusQualite getTypeprocessus() {
		return typeprocessus;
	}








	public void setTypeprocessus(TypeProcessusQualite typeprocessus) {
		this.typeprocessus = typeprocessus;
	}








	public Long getIdTypeProcessus() {
		return idTypeProcessus;
	}








	public void setIdTypeProcessus(Long idTypeProcessus) {
		this.idTypeProcessus = idTypeProcessus;
	}








	public String getCodeTypeProcessus() {
		return codeTypeProcessus;
	}








	public void setCodeTypeProcessus(String codeTypeProcessus) {
		this.codeTypeProcessus = codeTypeProcessus;
	}








	public String getLibelleTypeProcessus() {
		return libelleTypeProcessus;
	}








	public void setLibelleTypeProcessus(String libelleTypeProcessus) {
		this.libelleTypeProcessus = libelleTypeProcessus;
	}

	

	

    
}
