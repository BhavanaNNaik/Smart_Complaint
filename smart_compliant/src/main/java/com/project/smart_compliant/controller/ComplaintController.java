package com.project.smart_compliant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.smart_compliant.entity.Complaint;
import com.project.smart_compliant.service.ComplaintService;

@RestController
@RequestMapping("/complaint")
public class ComplaintController {
   
	@Autowired
	private ComplaintService complaintService;
	
	@GetMapping
	public List<Complaint> getAllComplaint(){
		return complaintService.getAllComplaint();
	}
	
	@PostMapping("/create")
	public Complaint createComplaint(@RequestBody Complaint complaint) {
		return complaintService.createComplaint(complaint);
	}
	
	
	@GetMapping("/{id}")
	public Complaint getById(@PathVariable Long id) {
		return complaintService.getById(id);
	}
	
	@PostMapping("/user/userid")
	public List<Complaint> getComplaintByUserId(@PathVariable Long userid){
		return complaintService.getComplaintByUserId(userid);
	}
	
}
