package com.EmpManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.EmpManagement.model.Employee;
import com.EmpManagement.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	EmployeeService empservice;
	
	@PostMapping("/addEmp")
	public String addEmployee(@RequestBody Employee e)
	{
		return empservice.addEmployee(e);
		
	}
	
	@GetMapping("/getAllEmp")
	public List<Employee> getAllEmployee()
	{
		return empservice.getAllEmployee();
	}
	
	@GetMapping("/findById/{id}")
	public Employee findById(@PathVariable("id") int id)
	{
		return empservice.finfById(id);
	}
	
	@DeleteMapping("/deleteByEmp/{id}")
	public String deleteEmpById(@PathVariable("id") int id)
	{
		return empservice.deleteStudent(id);
	}
	
	@PutMapping("/updateEmp")
	public String updateEmp(@RequestBody Employee e)
	{
		return empservice.updateEmployee(e);
	}
	
	@GetMapping("/findByName/{name}")
	public List<Employee> findByName(@PathVariable("name") String name)
	{
		return empservice.findByName(name);
	}
	
	@GetMapping("/findBetweenAge")
	public List<Employee> findByAge()
	{
		return empservice.findBetweenAge();
	}
	
	@GetMapping("/findByAddressandAge/{address}/{age}")
	public List<Employee> findByAddressAndAge(@PathVariable("address") String address, @PathVariable("age") int age)
	{
		return empservice.findByAddressAndAge(address, age);
	}
	
	@RequestMapping("/")
	public String hello()
	{
		return "Hello";
	}
	
	

}
