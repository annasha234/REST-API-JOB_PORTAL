package com.capgemini.training.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.capgemini.training.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application,Integer>{
	List<Application> findByJob_Id(int jobId);
	
	List<Application> findByJs_Id(int jobSeekerId);
}