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
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(uniqueConstraints=@UniqueConstraint(name="uni_code_exigence_chapitre", columnNames={"code", "societe"}))
public class ExigencesChapitre extends TracabiliteSubClass implements Serializable{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "exigence_chapitre_seq")
	@SequenceGenerator(name = " exigence_chapitre_seq", sequenceName = "exigence_chapitre_seq", allocationSize = 1)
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
	
	@NotNull
	@ManyToOne
	@JoinColumn(name = "id_normative", foreignKey = @ForeignKey(name = "fk_norme"), updatable = false)
	private ExigenceNormative normmative;
	
	
	@NotNull
	@ManyToOne
	@JoinColumn(name = "id_chapitre", foreignKey = @ForeignKey(name = "fk_chapitre"), updatable = false)
	private ChapitreNormeQualite chapitre;
	
	
	


	public ExigencesChapitre(Long id, @NotNull @Size(max = 50) String code, @NotNull @Size(max = 500) String libelle,
			@Size(max = 4000) String specifications, @NotNull ExigenceNormative normmative,
			@NotNull ChapitreNormeQualite chapitre) {
		super();
		this.id = id;
		this.code = code;
		this.libelle = libelle;
		this.specifications = specifications;
		this.normmative = normmative;
		this.chapitre = chapitre;
	}


	public ExigencesChapitre() {
		super();
		// TODO Auto-generated constructor stub
	}


	public ExigencesChapitre(@NotNull Date createdDate, @NotNull Long createdBy,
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


	public String getSpecifications() {
		return specifications;
	}


	public void setSpecifications(String specifications) {
		this.specifications = specifications;
	}


	public ExigenceNormative getNormmative() {
		return normmative;
	}


	public void setNormmative(ExigenceNormative normmative) {
		this.normmative = normmative;
	}


	public ChapitreNormeQualite getChapitre() {
		return chapitre;
	}


	public void setChapitre(ChapitreNormeQualite chapitre) {
		this.chapitre = chapitre;
	}


	
	
	
	
}
