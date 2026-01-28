package com.crud.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.crud.entities.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {
	List<Employee> findByName(String name);

	

	List<Employee> findByNameAndAddress(String name, String address);
	
	@Query("select e from Employee e ")
	List<Employee> getaAlEmployees();
}
