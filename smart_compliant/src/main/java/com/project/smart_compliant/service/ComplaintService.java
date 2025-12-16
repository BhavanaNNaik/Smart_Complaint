package com.project.smart_compliant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.project.smart_compliant.entity.Complaint;
import com.project.smart_compliant.enums.Status;
import com.project.smart_compliant.repository.ComplaintRepository;

public class ComplaintService {
	
	
	@Autowired
	private ComplaintRepository complaintRepository;

	public List<Complaint> getAllComplaint() {
		return complaintRepository.findAll();
	}

	public Complaint createComplaint(Complaint complaint) {
		complaint.setStatus(Status.PENDING);
		return complaintRepository.save(complaint);
		
	}

	public Complaint getById(Long id) {
		return complaintRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Complaint not found"));
		
	}

	public List<Complaint> getComplaintByUserId(Long userid) {
		return complaintRepository.fingByUserId(userid);
	}

}
