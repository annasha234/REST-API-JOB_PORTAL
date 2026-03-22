package com.capgemini.training.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.training.dao.EmployerRepository;
import com.capgemini.training.entity.Employer;

@Service
public class EmployerService {
	@Autowired
	EmployerRepository emprepo;
	
	public Employer store(Employer emp) {
		return emprepo.save(emp);
	}
	
	public List<Employer> getAllEmployers(){
		return emprepo.findAll();
	}
	
	public Employer getEmployerById(int id) {
		return emprepo.findById(id).orElse(null);
	}
	
	public void deleteEmployerById(int id) {
		emprepo.deleteById(id);
	}
	
	public Employer updateEmployer(Employer emp, int id) {
		Employer e = emprepo.findById(id).orElse(null);
		
		e.setEmp_name(emp.getEmp_name());
		e.setCompany_name(emp.getCompany_name());
		e.setEmail(emp.getEmail());
		return emprepo.save(e);
	}

}