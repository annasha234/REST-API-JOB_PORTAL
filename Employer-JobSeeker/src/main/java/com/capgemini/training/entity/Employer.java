package com.capgemini.training.entity;

import jakarta.persistence.*;

@Entity
@Table(name="employer")
public class Employer {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(name="emp_name")
	private String emp_name;
	
	@Column(name="emp_email")
	private String emp_email;
	
	@Column(name="company_name")
	private String company_name;

	public int getId() {
		return id;
	}

	public String getEmp_name() {
		return emp_name;
	}

	public String getEmail() {
		return emp_email;
	}

	public String getCompany_name() {
		return company_name;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}

	public void setEmail(String emp_email) {
		this.emp_email = emp_email;
	}

	public void setCompany_name(String company_name) {
		this.company_name = company_name;
	}
	
	

}