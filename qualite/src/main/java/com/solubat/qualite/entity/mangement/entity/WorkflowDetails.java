package com.solubat.qualite.entity.mangement.entity;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.solubat.qualite.entity.superCalss.TracabiliteSubClass;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Entity
public class WorkflowDetails extends TracabiliteSubClass implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "work_det_seq")
	@SequenceGenerator(name = "work_det_seq" , sequenceName = "work_det_seq", allocationSize = 1)
	private Long id; 
	
	@NotNull
	@Column
	private int ordre ;
	
	@NotNull
	@Column
	private int tempsExecution;
	
	
	//@NotNull
	@Column
	private Long personnel;
	
	@Transient
	private String matricule;
	@Transient
	private String nomPrenom;
	@Transient
	private String nom;
	@Transient
	private String prenom;
	
	@Transient
	private String fonctionPersonnel;
	
	
	@ManyToOne//(fetch = FetchType.LAZY)
    @JoinColumn(name = "documentSMQ_id", updatable = false)
	@JsonBackReference
    private DocumentSMQ documentSMQ;
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getOrdre() {
		return ordre;
	}

	public void setOrdre(int ordre) {
		this.ordre = ordre;
	}

	public int getTempsExecution() {
		return tempsExecution;
	}

	public void setTempsExecution(int tempsExecution) {
		this.tempsExecution = tempsExecution;
	}

	public Long getPersonnel() {
		return personnel;
	}

	public void setPersonnel(Long personnel) {
		this.personnel = personnel;
	}

	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	public String getNomPrenom() {
		return nomPrenom;
	}

	public void setNomPrenom(String nomPrenom) {
		this.nomPrenom = nomPrenom;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public String getFonctionPersonnel() {
		return fonctionPersonnel;
	}

	public void setFonctionPersonnel(String fonctionPersonnel) {
		this.fonctionPersonnel = fonctionPersonnel;
	}


	

	

	public DocumentSMQ getDocumentSMQ() {
		return documentSMQ;
	}

	public void setDocumentSMQ(DocumentSMQ documentSMQ) {
		this.documentSMQ = documentSMQ;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public WorkflowDetails(Long id, @NotNull int ordre, @NotNull int tempsExecution, Long personnel, String matricule,
			String nomPrenom, String nom, String prenom, String fonctionPersonnel) {
		super();
		this.id = id;
		this.ordre = ordre;
		this.tempsExecution = tempsExecution;
		this.personnel = personnel;
		this.matricule = matricule;
		this.nomPrenom = nomPrenom;
		this.nom = nom;
		this.prenom = prenom;
		this.fonctionPersonnel = fonctionPersonnel;
		
		
	}

	public WorkflowDetails() {
		super();
		// TODO Auto-generated constructor stub
	}

	public WorkflowDetails(@NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, @NotNull Date lastModifiedDate, @NotNull Long lastModifiedBy,
			@NotNull @Size(max = 100) String lastModifiedHost) {
		super(createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
		// TODO Auto-generated constructor stub
	}


		

}
