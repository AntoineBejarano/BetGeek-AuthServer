package io.betgeek.authserver.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name = "clubs")
@Data
public class Club {

	@Id
	private String id;
	
	@Column(nullable = false, unique = true)
	private String name;
	
	@Column
	private String description;
	
	@Column(nullable = false)
	private Boolean active;
	
	@Column(name = "create_date")
	private Date createDate;

	@Column(name = "modify_date")
	private Date modifyDate;
	
	@PrePersist
	protected void onCreate() {
		createDate = new Date();
		if (active == null) {
			active = true;
		}
	}
	
	@PreUpdate
	protected void onUpdate() {
		modifyDate = new Date();
	}
	
}
