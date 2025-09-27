package com.sathya.restapi.service;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.exception.EmployeeNotFoundException;
import com.sathya.restapi.exception.IllegalDepartmentException;
import com.sathya.restapi.model.Employee;
import com.sathya.restapi.repository.EmployeeRepository;



@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepository employeeRepository;
	
	// Allowed departments
	private static final Set<String> ALLOWED_DEPARTMENTS = 
	        new HashSet<>(Arrays.asList("Dev", "UI", "HR", "QA"));

	
	    EmployeeService(EmployeeRepository employeeRepository) {
	        this.employeeRepository = employeeRepository;
	    }

	public Employee saveEmployeeData(Employee employeeResource) {
		
		String dept = employeeResource.getDept().trim();
		
		if(ALLOWED_DEPARTMENTS.contains(dept)) {
			return employeeRepository.save(employeeResource);
		}
		else {
			throw new IllegalDepartmentException("Please enter valid department");
		}
		
		
		
	}

	public List<Employee> getAllEmployee() {
		 List<Employee> employees =  employeeRepository.findAll();
		 return employees;
		
	}

	public Employee getEmployeeById(Long id) {
		Optional<Employee> optionalEmp = employeeRepository.findById(id);
		
		return optionalEmp.orElseThrow(() -> new EmployeeNotFoundException("EmployeeData on id "+id+"not found"));
		
	}

	public void deleteEmpById(Long id) {
		
//	EmployeeResource employeeResource =  employeeRepository.deleteById(id);
		
		 if(employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
		}
		else {
			throw new RuntimeException("The data on that id is not found");
		}
	}

	public Employee updateEmployeeById(Long id, Employee updatedEmployee) {
		
//		getting employee data based on id
		Optional<Employee> optionalEmployee = employeeRepository.findById(id);
		
		Employee existingEmployee = optionalEmployee.orElseThrow(() -> new RuntimeException("Data not found"));
		
//		updating the employee data
		existingEmployee.setName(updatedEmployee.getName());
		existingEmployee.setDept(updatedEmployee.getDept());
		existingEmployee.setGender(updatedEmployee.getGender());
		existingEmployee.setSalary(updatedEmployee.getSalary());
		
		return employeeRepository.save(existingEmployee);
		
	}

	public Employee updateSpecificEle(Long id, Map<String, Object> updateSpecificEle) {
		
		Optional<Employee> optionElement = employeeRepository.findById(id);
		
		Employee existingEmployee = optionElement.orElseThrow(() -> new RuntimeException("Data not found"));
		
		updateSpecificEle.forEach((k,v) -> 
				
		{
			switch (k) {
			case "name": existingEmployee.setName((String)v);
					break;
					
			case "salary": existingEmployee.setSalary((Double)v);
					break;
					
			case "dept": existingEmployee.setDept((String)v);
					break;
					
			case "gender": existingEmployee.setGender((String)v);
					break;
			
			default:
				throw new IllegalArgumentException("Unexpected value: " + k);
			}
	
		}
				
				);
		
		
		return employeeRepository.save(existingEmployee);
		
	}

	public List<Employee> saveAllEmployee(List<Employee> listOfEmployees) {
		
		List<Employee> savedData = employeeRepository.saveAll(listOfEmployees);
		
		return savedData;
		
	}

	public Long getCountOfEmp() {
		
		long countOfEmp = employeeRepository.count();
		
		return countOfEmp;
		
	}

	public void deleteAllEmp() {
		
		employeeRepository.deleteAll();
		
	}
	
}

