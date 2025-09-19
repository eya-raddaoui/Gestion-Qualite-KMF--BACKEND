package com.solubat.qualite.entity.donneDeBase;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.solubat.qualite.entity.superCalss.Tracabilite;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
@Entity
@Table(name = "resources_processus", schema = "qualite")
public class ResourcesProcessus extends Tracabilite implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Resources_Processus_seq")
	@SequenceGenerator(name = "Resources_Processus_seq", sequenceName = "Resources_Processus_seq", allocationSize = 1)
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
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_typeprocessus", foreignKey = @ForeignKey(name = "fk_type_processus"), updatable = true)
//	@JsonManagedReference
	private TypeProcessusQualite typeprocessus ;

	public ResourcesProcessus() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	public ResourcesProcessus(@NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, @NotNull Date lastModifiedDate, @NotNull Long lastModifiedBy,
			@NotNull @Size(max = 100) String lastModifiedHost, Long id, @NotNull @Size(max = 50) String code,
			@NotNull @Size(max = 500) String libelle, @Size(max = 4000) String specifications,
			Long idType,String codeType,String libelleType) {
		super(createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
		this.id = id;
		this.code = code;
		this.libelle = libelle;
		this.specifications = specifications;
		this.typeprocessus = new TypeProcessusQualite();
		
		this.typeprocessus.setId(idType);
		this.typeprocessus.setCode(codeType);
		this.typeprocessus.setLibelle(libelleType);
	}



	public ResourcesProcessus(Long id, @NotNull @Size(max = 50) String code, @NotNull @Size(max = 500) String libelle) {
		super();
		this.id = id;
		this.code = code;
		this.libelle = libelle;
	}
	
	
	public ResourcesProcessus(Long id, @NotNull @Size(max = 50) String code, @NotNull @Size(max = 500) String libelle,
			Long idType,String codeType,String libelleType) {
		super();
		this.id = id;
		this.code = code;
		this.libelle = libelle;
		
        this.typeprocessus = new TypeProcessusQualite();
		
		this.typeprocessus.setId(idType);
		this.typeprocessus.setCode(codeType);
		this.typeprocessus.setLibelle(libelleType);
	}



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

	public TypeProcessusQualite getTypeprocessus() {
		return typeprocessus;
	}

	public void setTypeprocessus(TypeProcessusQualite typeprocessus) {
		this.typeprocessus = typeprocessus;
	}
	
	
	

	

	

	



}
