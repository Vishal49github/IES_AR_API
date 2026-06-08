package com.vishalit.bindings;

import java.time.LocalDate;

import lombok.Data;

@Data
public class App {
	
	private String fullName;
	
	private String email;
	
	private String phNo;
	
	private String gender;
	
	private LocalDate dob;
	
	private Long ssn;
	
	private Integer userId;   //userId is caseWorker id basically
}
