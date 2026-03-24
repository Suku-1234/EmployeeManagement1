package com.EmpManagement.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.EmpManagement.model.Employee;

public interface EmpRepository extends CrudRepository<Employee, Integer>{

	@Query("from Employee where empName=?1")
	List<Employee> findByName(String name);
	
	@Query("from Employee where empAge between 25 and 28")
	List<Employee> findBetweenAge();
	
	@Query("from Employee where empAddress=?1 and empAge=?2")
	List<Employee> findByAddressAndAge(String address,int age);
	
	
}
