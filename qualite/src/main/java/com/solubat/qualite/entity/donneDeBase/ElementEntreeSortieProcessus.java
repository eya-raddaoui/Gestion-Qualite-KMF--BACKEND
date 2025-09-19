package com.solubat.qualite.entity.donneDeBase;

import java.io.Serializable;
import java.util.Date;

import com.solubat.qualite.entity.superCalss.Tracabilite;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
@Entity
@Table(name = "element_entree_sortie_processus", uniqueConstraints = @UniqueConstraint(name = "uni_code_element_entree_sortie_processus", columnNames = {"code", "societe"}))
public class ElementEntreeSortieProcessus extends Tracabilite implements Serializable{
	 @Id
	    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "element_entree_sortie_processus_seq")
	    @SequenceGenerator(name = "element_entree_sortie_processus_seq", sequenceName = "element_entree_sortie_processus_seq", allocationSize = 1)
	    private Long id;

	    @NotNull
	    @Size(max = 50)
	    private String code;

	    @NotNull
	    @Size(max = 500)
	    private String libelle;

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

		public ElementEntreeSortieProcessus() {
			super();
			// TODO Auto-generated constructor stub
		}

		public ElementEntreeSortieProcessus(@NotNull Long societe, @NotNull Date createdDate, @NotNull Long createdBy,
				@NotNull @Size(max = 100) String createdHost, @NotNull Date lastModifiedDate,
				@NotNull Long lastModifiedBy, @NotNull @Size(max = 100) String lastModifiedHost) {
			super(societe, createdDate, createdBy, createdHost, lastModifiedDate, lastModifiedBy, lastModifiedHost);
			// TODO Auto-generated constructor stub
		}

		public ElementEntreeSortieProcessus(Long id, @NotNull @Size(max = 50) String code,
				@NotNull @Size(max = 500) String libelle, @Size(max = 4000) String specifications) {
			super();
			this.id = id;
			this.code = code;
			this.libelle = libelle;
			this.specifications = specifications;
		}
	    
}
