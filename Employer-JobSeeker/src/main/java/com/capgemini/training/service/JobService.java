package com.capgemini.training.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.training.dao.JobRepository;
import com.capgemini.training.entity.Job;

@Service
public class JobService {
	@Autowired
	JobRepository jrepo;
	
	public Job store(Job job) {
		return jrepo.save(job);
	}
	
	public List<Job> getAll(){
		return jrepo.findAll();
	}
	
	public Job getById(int id) {
		return jrepo.findById(id).orElse(null);
	}
	
	public Job update(int id, Job job) {
		Job j=jrepo.findById(id).orElse(null);
		
		j.setDescription(job.getDescription());
		j.setLocation(job.getLocation());
		j.setSalary(job.getSalary());
		j.setTitle(job.getTitle());
		
		return jrepo.save(j);
	}

	public void delete(int id) {
		jrepo.deleteById(id);
	}
	
	public List<Job> search(String keyword){
		return jrepo.findByTitleContainingIgnoreCase(keyword);
	}
}