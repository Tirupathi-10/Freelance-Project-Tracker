package com.sb.FreelanceProjectTrackerapp.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sb.FreelanceProjectTrackerapp.Entity.FreelanceProject;

@Repository
public interface FreelanceProjectRepo extends JpaRepository<FreelanceProject, Long> {

	List<FreelanceProject> findByprojectStatus(String projectStatus);

	List<FreelanceProject> findByPaymentStatus(String paymentStatus);

	List<FreelanceProject> findByClientName(String clientName);

	List<FreelanceProject> findByProjectName(String projectName);

	List<FreelanceProject> findByTechnologies(String technologies);
	
	List<FreelanceProject> findByTechnologiesContains(String technologies);

}
