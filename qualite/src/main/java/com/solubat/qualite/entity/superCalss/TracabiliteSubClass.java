package com.solubat.qualite.entity.superCalss;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@MappedSuperclass
public class TracabiliteSubClass {
	
	@Column(updatable = false)
	@NotNull
	@Temporal(TemporalType.TIMESTAMP)
	private Date createdDate;

	@NotNull
	private Long createdBy;

	@Column(length = 100, updatable = false)
	@NotNull
	@Size(max = 100)
	private String createdHost;

	@NotNull
	@Temporal(TemporalType.TIMESTAMP)
	private Date lastModifiedDate;

	@NotNull
	private Long lastModifiedBy;

	@Column(length = 100)
	@NotNull
	@Size(max = 100)
	private String lastModifiedHost;

	public TracabiliteSubClass() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TracabiliteSubClass(@NotNull Date createdDate, @NotNull Long createdBy,
			@NotNull @Size(max = 100) String createdHost, @NotNull Date lastModifiedDate, @NotNull Long lastModifiedBy,
			@NotNull @Size(max = 100) String lastModifiedHost) {
		super();
		this.createdDate = createdDate;
		this.createdBy = createdBy;
		this.createdHost = createdHost;
		this.lastModifiedDate = lastModifiedDate;
		this.lastModifiedBy = lastModifiedBy;
		this.lastModifiedHost = lastModifiedHost;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedHost() {
		return createdHost;
	}

	public void setCreatedHost(String createdHost) {
		this.createdHost = createdHost;
	}

	public Date getLastModifiedDate() {
		return lastModifiedDate;
	}

	public void setLastModifiedDate(Date lastModifiedDate) {
		this.lastModifiedDate = lastModifiedDate;
	}

	public Long getLastModifiedBy() {
		return lastModifiedBy;
	}

	public void setLastModifiedBy(Long lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}

	public String getLastModifiedHost() {
		return lastModifiedHost;
	}

	public void setLastModifiedHost(String lastModifiedHost) {
		this.lastModifiedHost = lastModifiedHost;
	}
	
	

}
