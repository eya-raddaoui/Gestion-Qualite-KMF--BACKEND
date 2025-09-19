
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
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(uniqueConstraints=@UniqueConstraint(name="uni_code_document_qualite", columnNames={"code", "societe"}))

public class DocumentQualite extends Tracabilite implements Serializable {
	
	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "document_qualite_seq")
	@SequenceGenerator(name = "document_qualite_seq", sequenceName = "document_qualite_seq", allocationSize = 1)
	private Long id;

	
	@NotNull
	@Column(length = 50)
	@Size(max = 50)
	private String code;

	@NotNull
	@Column(length = 500)
	@Size(max = 500)
	private String libelle;
	
	@Column(name = "type")
	@NotNull
	private String type;
	

	@Column(length = 4000)
	@Size(max = 4000)
	private String specifications;


	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_type_document", foreignKey = @ForeignKey(name = "fk_type_document_doc"), updatable = true)
	private TypeDocumentQualite typeDocument ;
 
	@OnDelete(action = OnDeleteAction.CASCADE)
	@OneToMany(mappedBy = "document", cascade = { CascadeType.ALL }, fetch = FetchType.LAZY, orphanRemoval = true)
	public Set<VersionDocument> version ;
	
	
	
	

	public Set<VersionDocument> getVersion() {
		return version;
	}


	public void setVersion(Set<VersionDocument> version) {
		this.version = version;
	}


	public DocumentQualite(Set<VersionDocument> version) {
		super();
		this.version = version;
	}


	public DocumentQualite(@NotNull TypeDocumentQualite typeDocument) {
		super();
		this.typeDocument = typeDocument;
	}


	public TypeDocumentQualite getTypeDocument() {
		return typeDocument;
	}


	public void setTypeDocument(TypeDocumentQualite typeDocument) {
		this.typeDocument = typeDocument;
	}


	public DocumentQualite() {
		super();
		// TODO Auto-generated constructor stub
	}


	public DocumentQualite(@NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, @NotNull Date lastModifiedDate, @NotNull Long lastModifiedBy,
			@NotNull @Size(max = 100) String lastModifiedHost) {
		super(createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
		// TODO Auto-generated constructor stub
	}


	
	

	

	public DocumentQualite(@NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, @NotNull Date lastModifiedDate, @NotNull Long lastModifiedBy,
			@NotNull @Size(max = 100) String lastModifiedHost, Long id, @NotNull @Size(max = 50) String code,
			@NotNull @Size(max = 500) String libelle, @NotNull String type, @Size(max = 4000) String specifications,
			Long idTypeDoc, String codeTypeDoc ,String libelleTypeDoc) {
		super(createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
		this.id = id;
		this.code = code;
		this.libelle = libelle;
		this.type = type;
		this.specifications = specifications;
		this.typeDocument = new TypeDocumentQualite();
		
		this.typeDocument.setId(idTypeDoc);
		this.typeDocument.setCode(codeTypeDoc);
		this.typeDocument.setLibelle(libelleTypeDoc);
		
	}
	
	
	public DocumentQualite( Long id, @NotNull @Size(max = 50) String code,
			@NotNull @Size(max = 500) String libelle, @Size(max = 4000) String specifications, @NotNull String type
			) {
		super();
		this.id = id;
		this.code = code;
		this.libelle = libelle;
		this.specifications = specifications;
		this.type = type;
		
		
		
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


	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}


	public String getSpecifications() {
		return specifications;
	}


	public void setSpecifications(String specifications) {
		this.specifications = specifications;
	}
	
	
	

	
	

}
