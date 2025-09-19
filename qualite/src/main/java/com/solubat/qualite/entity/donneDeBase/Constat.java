package com.solubat.qualite.entity.donneDeBase;

import java.io.Serializable;
import java.util.Date;

import com.solubat.qualite.entity.superCalss.Tracabilite;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(uniqueConstraints=@UniqueConstraint(name="uni_code_constat", columnNames={"code", "societe"}))
public class Constat extends Tracabilite implements Serializable {

   
    
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "constat_seq")
	@SequenceGenerator(name = " constat_seq", sequenceName = "constat_seq", allocationSize = 1)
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
    private String specification;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "type_constat_id")
    private TypeConstat typeConstat;

    // GETTERS & SETTERS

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

    public String getSpecification() {
        return specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public TypeConstat getTypeConstat() {
        return typeConstat;
    }

    public void setTypeConstat(TypeConstat typeConstat) {
        this.typeConstat = typeConstat;
    }

	public Constat() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Constat(@NotNull Long societe, @NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, @NotNull Date lastModifiedDate, @NotNull Long lastModifiedBy,
			@NotNull @Size(max = 100) String lastModifiedHost) {
		super(societe, createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
		// TODO Auto-generated constructor stub
	}
	public Constat(Long id, @NotNull @Size(max = 50) String code, @NotNull @Size(max = 500) String libelle,
            @Size(max = 4000) String specification, Long idtype, String codetype, String libelletype, @NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, @NotNull Date lastModifiedDate, @NotNull Long lastModifiedBy,
			@NotNull @Size(max = 100) String lastModifiedHost) {
		super( createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
 this.id = id;
 this.code = code;
 this.libelle = libelle;
 this.specification = specification;

 this.typeConstat = new TypeConstat();
 this.typeConstat.setId(idtype);
 this.typeConstat.setCode(codetype);
 this.typeConstat.setLibelle(libelletype);
}

}
