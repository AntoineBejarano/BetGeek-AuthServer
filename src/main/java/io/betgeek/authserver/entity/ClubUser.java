package io.betgeek.authserver.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name = "club_users")
@Data
public class ClubUser {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "id_club", nullable = false)
	private String idClub;
	
	@Column(name = "id_user", nullable = false)
	private String idUser;
	
	@Column(name = "is_admin", nullable = false)
	private Boolean isAdmin;
	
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
		if (isAdmin == null) {
			isAdmin = false;
		}
	}
	
	@PreUpdate
	protected void onUpdate() {
		modifyDate = new Date();
	}
	
}
