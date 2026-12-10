package com.dcl.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class User {
	@Id
	@GeneratedValue	(strategy = GenerationType.IDENTITY)
	private Integer userId;
	
	private String email;
	
	private String password;
	
	@OneToOne(mappedBy = "user",fetch=FetchType.LAZY)	
	private Profile profile;
	
	@OneToOne(mappedBy = "user",fetch=FetchType.LAZY)
	private Cart cart;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="role_id")
	private Role role;
	
	@OneToMany(mappedBy="user")
	private List<Orders> orders;
		
}
