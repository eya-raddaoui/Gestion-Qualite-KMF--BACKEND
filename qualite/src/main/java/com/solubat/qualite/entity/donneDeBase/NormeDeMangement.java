package com.solubat.qualite.entity.donneDeBase;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.solubat.qualite.entity.superCalss.Tracabilite;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(uniqueConstraints=@UniqueConstraint(name="uni_code_norme_mangement", columnNames={"code", "societe"}))
public class NormeDeMangement extends Tracabilite implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "norme_mangement_seq")
	@SequenceGenerator(name = " norme_mangement_seq", sequenceName = "norme_mangement_seq", allocationSize = 1)
	private Long id;

	
	@NotNull
	@Column(length = 50)
	@Size(max = 50)
	private String code;

	@NotNull
	@Column(length = 500)
	@Size(max = 500)
	private String libelle;
	
	
	@OnDelete(action = OnDeleteAction.CASCADE)
	@OneToMany(mappedBy = "norme", cascade = { CascadeType.ALL }, fetch = FetchType.LAZY, orphanRemoval = true)
	public Set<ChapitreNormeQualite> chapitreNorme ;

	public NormeDeMangement() {
		super();
		// TODO Auto-generated constructor stub
	}

	public NormeDeMangement(@NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, @NotNull Date lastModifiedDate, @NotNull Long lastModifiedBy,
			@NotNull @Size(max = 100) String lastModifiedHost) {
		super(createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
		// TODO Auto-generated constructor stub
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

	public Set<ChapitreNormeQualite> getChapitreNorme() {
		return chapitreNorme;
	}

	public void setChapitreNorme(Set<ChapitreNormeQualite> chapitreNorme) {
		this.chapitreNorme = chapitreNorme;
	}
	
	
	
}
