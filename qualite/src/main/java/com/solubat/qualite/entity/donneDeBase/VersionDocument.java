package com.solubat.qualite.entity.donneDeBase;

import java.io.Serializable;
import java.util.Date;

import com.solubat.qualite.entity.superCalss.TracabiliteSubClass;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Entity
public class VersionDocument extends TracabiliteSubClass implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "version_document_seq")
	@SequenceGenerator(name = " version_document_seq", sequenceName = "version_document_seq", allocationSize = 1)
	private Long id;

	@NotNull
	@Temporal(TemporalType.DATE) 
	private Date dateVersion;
	
	@NotNull
	@Column(length = 50)
	@Size(max = 50)
	private String version;
	
	
	
	
	@NotNull
	@Column(length = 50)
	@Size(max = 50)
	private String nomDoc;
	
	
	@NotNull
	@ManyToOne
	@JoinColumn(name = "id_document", foreignKey = @ForeignKey(name = "fk_document"), updatable = false)
	private DocumentQualite document;
	
	
	
	

	public DocumentQualite getDocument() {
		return document;
	}

    




	public VersionDocument(Long id, @NotNull Date dateVersion, @NotNull @Size(max = 50) String version,
			@NotNull @Size(max = 50) String nomDoc) {
		super();
		this.id = id;
		this.dateVersion = dateVersion;
		this.version = version;
		this.nomDoc = nomDoc;
	}






	public VersionDocument() {
		super();
		// TODO Auto-generated constructor stub
	}






	public VersionDocument(java.util.@NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, java.util.@NotNull Date lastModifiedDate,
			@NotNull Long lastModifiedBy, @NotNull @Size(max = 100) String lastModifiedHost) {
		super(createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
		// TODO Auto-generated constructor stub
	}






	public VersionDocument(java.util.@NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, java.util.@NotNull Date lastModifiedDate,
			@NotNull Long lastModifiedBy, @NotNull @Size(max = 100) String lastModifiedHost, Long id,
			@NotNull Date dateVersion, @NotNull @Size(max = 50) String version,
			@NotNull @Size(max = 50) String nomDoc) {
		super(createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
		this.id = id;
		this.dateVersion = dateVersion;
		this.version = version;
		this.nomDoc = nomDoc;
	}
	
	






	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getDateVersion() {
		return dateVersion;
	}

	public void setDateVersion(Date dateVersion) {
		this.dateVersion = dateVersion;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getNomDoc() {
		return nomDoc;
	}

	public void setNomDoc(String nomDoc) {
		this.nomDoc = nomDoc;
	}

	public void setDocument(DocumentQualite document) {
		this.document = document;
	}
	
	

	

	
}
