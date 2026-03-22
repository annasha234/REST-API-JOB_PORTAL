package com.capgemini.training.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.training.dao.ApplicationRepository;
import com.capgemini.training.dao.JobRepository;
import com.capgemini.training.dao.JobSeekerRepository;
import com.capgemini.training.entity.Application;
import com.capgemini.training.entity.Job;
import com.capgemini.training.entity.JobSeeker;

@Service
public class ApplicationService {

	@Autowired
	ApplicationRepository apprepo;
	
	@Autowired
	JobRepository jrepo;
	
	@Autowired
	JobSeekerRepository jsrepo;
	
	public Application apply(int jobId, int jobSeekerId) {
		Job job=jrepo.findById(jobId).orElse(null);
		
		JobSeeker js=jsrepo.findById(jobSeekerId).orElse(null);
		
		Application app=new Application();
		app.setJob(job);
		app.setJs(js);
		app.setStatus("APPLIED");
		
		return apprepo.save(app);
	}
	
	public List<Application> getByJob(int jobId){
		return apprepo.findByJob_Id(jobId);
	}
	
	public List<Application> getByJobSeeker(int jobSeekerId){
		return apprepo.findByJs_Id(jobSeekerId);
	}
}