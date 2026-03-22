package com.capgemini.training.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.training.dao.JobSeekerRepository;
import com.capgemini.training.entity.JobSeeker;

@Service
public class JobSeekerService {
	
	@Autowired
	JobSeekerRepository jsrepo;
	
	public JobSeeker store(JobSeeker js) {
		return jsrepo.save(js);
	}
	
	public List<JobSeeker> getAll(){
		return jsrepo.findAll();
	}
	
	public JobSeeker getById(int id) {
		return jsrepo.findById(id).orElse(null);
	}
	
	public void delete(int id) {
		jsrepo.deleteById(id);
	}
	public JobSeeker update(int id, JobSeeker js) {
		JobSeeker j = jsrepo.findById(id).orElse(null);
		
		j.setJs_email(js.getJs_email());
		j.setJs_experience(js.getJs_experience());
		j.setJs_name(js.getJs_name());
		j.setJs_skills(js.getJs_skills());
		
		return jsrepo.save(j);
	}

}