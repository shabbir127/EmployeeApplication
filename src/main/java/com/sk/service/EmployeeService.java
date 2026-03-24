package com.sk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sk.entity.Employee;
import com.sk.repository.EmployeeRepository;

@Service
public class EmployeeService{

	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	public List<Employee> getAllEmployees()
	{
		return employeeRepository.findAll();
	}
	
	
	public Employee saveEmployee(Employee employee)
	{
		return employeeRepository.save(employee);
	}
	
	public Employee getIdByEmployee(int id)
	{
		return employeeRepository.findById(id).get();
	}
	
	
	public void deleteEmployeeByID(int id) {
		employeeRepository.deleteById(id);
		
	}
}
