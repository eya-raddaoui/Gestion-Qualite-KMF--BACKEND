package com.solubat.qualite.entity.donneDeBase;
import java.io.Serializable;
import java.util.Set;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.solubat.qualite.entity.superCalss.TracabiliteSubClass;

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
@Table(uniqueConstraints=@UniqueConstraint(name="uni_code_chapitre_norme", columnNames={"code", "societe"}))
public class ChapitreNormeQualite extends TracabiliteSubClass implements Serializable {
	 
		private static final long serialVersionUID = 1L;


		@Id
		@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "chapitre_norme_seq")
		@SequenceGenerator(name = "chapitre_norme_seq", sequenceName = "chapitre_norme_seq", allocationSize = 1)
		private Long id;

		
		@NotNull
		@Column(length = 50)
		@Size(max = 50)
		private String code;

		@NotNull
		@Column(length = 500)
		@Size(max = 500)
		private String libelle;
		
		
		@NotNull
		@ManyToOne
		@JoinColumn(name = "id_norme", foreignKey = @ForeignKey(name = "fk_chap"), updatable = false)
		private NormeDeMangement norme;
		
		
		
		@OnDelete(action = OnDeleteAction.CASCADE)
		@OneToMany(mappedBy = "chapitre", cascade = { CascadeType.ALL }, fetch = FetchType.LAZY, orphanRemoval = true)
		public Set<ExigencesChapitre> exigencesChapitre ;
		
		

		public ChapitreNormeQualite(Long id, @NotNull @Size(max = 50) String code,
				@NotNull @Size(max = 500) String libelle, @NotNull NormeDeMangement norme) {
			super();
			this.id = id;
			this.code = code;
			this.libelle = libelle;
			this.norme = norme;
		}


		public ChapitreNormeQualite() {
			super();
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


		public NormeDeMangement getNorme() {
			return norme;
		}


		public void setNorme(NormeDeMangement norme) {
			this.norme = norme;
		}


		public Set<ExigencesChapitre> getExigencesChapitre() {
			return exigencesChapitre;
		}


		public void setExigencesChapitre(Set<ExigencesChapitre> exigencesChapitre) {
			this.exigencesChapitre = exigencesChapitre;
		}


		



		
		

		
}
