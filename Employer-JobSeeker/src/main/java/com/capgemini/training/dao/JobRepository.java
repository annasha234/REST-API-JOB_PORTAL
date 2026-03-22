package com.capgemini.training.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.capgemini.training.entity.Job;

public interface JobRepository extends JpaRepository<Job,Integer>{
	List<Job> findByTitleContainingIgnoreCase(String keyword);
}