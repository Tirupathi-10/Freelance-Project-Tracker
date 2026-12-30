package com.sb.FreelanceProjectTrackerapp.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sb.FreelanceProjectTrackerapp.Entity.FreelanceProject;

@Service
public interface FreelanceProjectService {
	
	FreelanceProject addProject(FreelanceProject project);

	List<FreelanceProject> getAllProjects();

	FreelanceProject getProjectById(Long projectId);

	FreelanceProject updateProject(Long projectId, FreelanceProject project);

	void deleteProject(Long projectId);

	List<FreelanceProject> getProjectsByStatus(String projectStatus);

	List<FreelanceProject> getProjectsByPaymentStatus(String paymentStatus);

	List<FreelanceProject> getProjectsByClientName(String clientName);

	List<FreelanceProject> getProjectsByProjectName(String projectName);
	
	List<FreelanceProject> getProjectsByTechnology(String technologies);

}
