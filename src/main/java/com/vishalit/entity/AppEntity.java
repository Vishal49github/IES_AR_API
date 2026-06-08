package com.vishalit.entity;

import java.time.LocalDate;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

//This entity will be created by some User. And User is nothing but a citizen or case worker

@Table
@Getter
@Setter
@Entity(name="IES_APPS")
public class AppEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long caseNum;
	
	private String fullName;
	
	private String email;
	
	private String phNo;
	
	private String gender;
	
	private LocalDate dob;
	
	private Long ssn;
	
	@ManyToAny
	@JoinColumn(name="user_id")
	private UserEntity user;
	

}
