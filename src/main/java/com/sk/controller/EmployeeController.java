package com.sk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sk.entity.Employee;
import com.sk.service.EmployeeService;



@Controller()
@RequestMapping("/application")
public class EmployeeController {
	
	
	@Autowired
	private EmployeeService employeeService;


	
	@GetMapping("/employees")
	public String ShowAllEmployee(Model model)
	{
		List<Employee> list=employeeService.getAllEmployees();
		model.addAttribute("employees",list);
		return "index";
		
	}
	
	@GetMapping("/showNewEmployeeForm")
	public String addNewEmployee(Model model)
	{
		Employee employee=new Employee();
		model.addAttribute("employee",employee);
		return "new_employee";
	}
	
	@PostMapping("/saveEmployee")
	public String saveEmployee(@ModelAttribute("employee") Employee employee)
	{
		employeeService.saveEmployee(employee);
		return "redirect:/application/employees";		
	}
	
	
	@GetMapping("/showFormForUpdate/{id}")
	public String editEmployee(@PathVariable int id, Model model)
	{
		Employee employee=employeeService.getIdByEmployee(id);
		model.addAttribute("employee", employee);
        return "new_employee";
	}
	
	// Delete employee
    @GetMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployeeByID(id);
        return "redirect:/application/employees";
    }
	
	
}
