package com.sb.FreelanceProjectTrackerapp.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sb.FreelanceProjectTrackerapp.Entity.FreelanceProject;
import com.sb.FreelanceProjectTrackerapp.Repo.FreelanceProjectRepo;
import com.sb.FreelanceProjectTrackerapp.Service.FreelanceProjectService;

@Service
public class FreelanceProjectImpl implements FreelanceProjectService {

	@Autowired
	FreelanceProjectRepo freelanceProjectRepo;

	@Override
	public FreelanceProject addProject(FreelanceProject project) {
		return freelanceProjectRepo.save(project);
	}

	@Override
	public List<FreelanceProject> getAllProjects() {
		return freelanceProjectRepo.findAll();
	}

	@Override
	public FreelanceProject getProjectById(Long projectId) {
		return freelanceProjectRepo.findById(projectId).get();
	}

	@Override
	public FreelanceProject updateProject(Long projectId, FreelanceProject project) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteProject(Long projectId) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<FreelanceProject> getProjectsByStatus(String projectStatus) {
		return freelanceProjectRepo.findByprojectStatus(projectStatus);
	}

	@Override
	public List<FreelanceProject> getProjectsByPaymentStatus(String paymentStatus) {
		return freelanceProjectRepo.findByPaymentStatus(paymentStatus);
	}

	@Override
	public List<FreelanceProject> getProjectsByClientName(String clientName) {
		return freelanceProjectRepo.findByClientName(clientName);
	}

	@Override
	public List<FreelanceProject> getProjectsByProjectName(String projectName) {
		return freelanceProjectRepo.findByProjectName(projectName);
	}

	@Override
	public List<FreelanceProject> getProjectsByTechnology(String technologies) {
		return freelanceProjectRepo.findByTechnologiesContains(technologies);
	}

}
