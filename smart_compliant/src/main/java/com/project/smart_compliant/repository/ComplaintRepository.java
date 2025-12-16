package com.project.smart_compliant.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.smart_compliant.entity.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint, Long>{
	      
	         List <Complaint>fingByUserId(Long userid);

}
