package com.EmpManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EmpManagement.Repository.EmpRepository;
import com.EmpManagement.model.Employee;

@Service
public class EmployeeService {
	
	@Autowired
	EmpRepository empRepo;

	public String addEmployee(Employee e)
	{
		empRepo.save(e);
		return "employee added";
	}
	
	public List<Employee> getAllEmployee()
	{
		return  (List<Employee>) empRepo.findAll();
	}
	
	public Employee finfById(int id)
	{
		return empRepo.findById(id).get();
	}
	
	public String deleteStudent(int id)
	{
		empRepo.deleteById(id);
		return "emp deleted";
	}
	
	public String updateEmployee(Employee e)
	{
		empRepo.save(e);
		return "employee updated";
	}
	
	public List<Employee> findByName(String name)
	{
		return empRepo.findByName(name);
	}
	
	public List<Employee> findBetweenAge()
	{
		return empRepo.findBetweenAge();
	}
	
	public List<Employee> findByAddressAndAge(String address,int age)
	{
		return empRepo.findByAddressAndAge(address, age);
	}
}
