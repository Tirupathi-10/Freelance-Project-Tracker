package com.sb.FreelanceProjectTrackerapp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sb.FreelanceProjectTrackerapp.Entity.FreelanceProject;
import com.sb.FreelanceProjectTrackerapp.Service.FreelanceProjectService;

@RestController
@RequestMapping("/freelance")
public class FreelanceProjectController {

	@Autowired
	FreelanceProjectService freelanceProjectService;

	// http://localhost:9999/add
	@PostMapping("/add")
	ResponseEntity<FreelanceProject> addFreelanceProject(@RequestBody FreelanceProject freelanceProject) {
		FreelanceProject freelanceProjectTrack = freelanceProjectService.addProject(freelanceProject);
		return ResponseEntity.status(HttpStatus.CREATED).body(freelanceProjectTrack);
	}

	// http://localhost:9999/getProject/id/4
	@GetMapping("/getProject/id/{id}")
	FreelanceProject getByProjectId(@PathVariable Long id) {
		return freelanceProjectService.getProjectById(id);
	}

	// http://localhost:9999/getallProjects
	@GetMapping("/getallProjects")
	List<FreelanceProject> getAllProjects() {
		return freelanceProjectService.getAllProjects();
	}

	// http://localhost:9999/getProjects/status/
	@GetMapping("/getProjects/status/{projectStatus}")
	List<FreelanceProject> getProjectByStatus(@PathVariable String projectStatus) {
		return freelanceProjectService.getProjectsByStatus(projectStatus);
	}

	// http://localhost:9999/getPayment/
	@GetMapping("/getPayment/{paymentStatus}")
	List<FreelanceProject> getProjectPaymentStatus(@PathVariable String paymentStatus) {
		return freelanceProjectService.getProjectsByPaymentStatus(paymentStatus);
	}

	// http://localhost:9999/clientName/
	@GetMapping("/clientName/{clientName}")
	List<FreelanceProject> getProjectByClientName(@PathVariable String clientName) {
		return freelanceProjectService.getProjectsByClientName(clientName);
	}

	// http://localhost:9999/Technology/
	@GetMapping("/Technology/{technologies}")
	List<FreelanceProject> getProjectByTechnology(@PathVariable String technologies) {
		return freelanceProjectService.getProjectsByTechnology(technologies);
	}

	// http://localhost:9999/projectName/
	@GetMapping("/projectName/{projectName}")
	List<FreelanceProject> getProjectByName(@PathVariable String projectName) {
		return freelanceProjectService.getProjectsByProjectName(projectName);
	}

}
