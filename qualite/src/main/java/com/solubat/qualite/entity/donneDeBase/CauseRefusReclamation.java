package com.solubat.qualite.entity.donneDeBase;

import java.io.Serializable;
import java.util.Date;

import com.solubat.qualite.entity.superCalss.Tracabilite;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
@Entity
public class CauseRefusReclamation extends Tracabilite implements Serializable {
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cause_refus_reclamation _seq")
	@SequenceGenerator(name = "cause_refus_reclamation _seq", sequenceName = "cause_refus_reclamation _seq", allocationSize = 1)
	private Long id;

	
	@NotNull
	@Column(length = 50)
	@Size(max = 50)
	private String code;

	@NotNull
	@Column(length = 500)
	@Size(max = 500)
	private String libelle;
	
	
	
	@Column(length = 4000)
	@Size(max = 4000)
	private String specifications;



	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public String getCode() {
		return code;
	}



	public void setCode(String code) {
		this.code = code;
	}



	public String getLibelle() {
		return libelle;
	}



	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}



	public String getSpecifications() {
		return specifications;
	}



	public void setSpecifications(String specifications) {
		this.specifications = specifications;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	public CauseRefusReclamation() {
		super();
		// TODO Auto-generated constructor stub
	}



	public CauseRefusReclamation(@NotNull Long societe, @NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, @NotNull Date lastModifiedDate, @NotNull Long lastModifiedBy,
			@NotNull @Size(max = 100) String lastModifiedHost) {
		super(societe, createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
		// TODO Auto-generated constructor stub
	}



	public CauseRefusReclamation(Long id, @NotNull @Size(max = 50) String code,
			@NotNull @Size(max = 500) String libelle, @Size(max = 4000) String specifications) {
		super();
		this.id = id;
		this.code = code;
		this.libelle = libelle;
		this.specifications = specifications;
	}



}
