package com.example.docker_compose_mariadb;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	@Autowired
	EmployeeRepository employeeRepository;
	
	@RequestMapping("/test")
	public String test() {
		return "Test Successful";
	}
	
	@RequestMapping("/save")
	public Employee saveEmployee(@RequestBody Employee emp) {
		return employeeRepository.save(emp);
	}
	
	@RequestMapping("/get")
	public List<Employee> getEmployees() {
		return employeeRepository.findAll();
	}

}
