package com.sathya.restapi.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.model.Employee;
import com.sathya.restapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/employees")
public class EmployeeController {

//    private final EmployeeRepository employeeRepository;
	
	@Autowired
	EmployeeService employeeService;
	
//	
	
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employeeResource) {
		
//		// 1️⃣ Department must be from allowed list (case-insensitive)
//		boolean isDeptValid = ALLOWED_DEPARTMENTS.stream()
//		        .anyMatch(d -> d.equalsIgnoreCase(employeeResource.getDept()));
//
//		if (!isDeptValid) {
//		    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//		            .body("Invalid department. Allowed: " + ALLOWED_DEPARTMENTS);
//		}
//
//		// 2️⃣ Auto-correct: Name must start with capital letter
//		String empName = employeeResource.getName().trim();
//		employeeResource.setName(
//				empName.substring(0, 1).toUpperCase() + empName.substring(1).toLowerCase()
//		);
//		
//		// 3️⃣ Salary must be positive and above a threshold
//		if (employeeResource.getSalary() < 10000) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//					.body("Salary must be at least 10000");
//		}
//		
//		// 4️⃣ Gender should be either Male or Female
//		if (!(employeeResource.getGender().equalsIgnoreCase("Male") || 
//		      employeeResource.getGender().equalsIgnoreCase("Female"))) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//					.body("Gender must be either 'Male' or 'Female'");
//		}
//		
//		// 5️⃣ Trim spaces in dept (clean data)
//		employeeResource.setDept(employeeResource.getDept().trim());
//		
//		// 6️⃣ Ensure unique name+dept combination (dummy check for demo)
//		List<EmployeeResource> allEmployees = employeeService.getAllEmployee();
//		boolean exists = allEmployees.stream().anyMatch(
//				emp -> emp.getName().equalsIgnoreCase(employeeResource.getName()) 
//				    && emp.getDept().equalsIgnoreCase(employeeResource.getDept())
//		);
//		if (exists) {
//			return ResponseEntity.status(HttpStatus.CONFLICT)
//					.body("Employee with same name in this department already exists");
//		}
//		
//		// 7️⃣ Auto-correct: Ensure dept first letter is capitalized
//		String dept = employeeResource.getDept();
//		employeeResource.setDept(dept.substring(0, 1).toUpperCase() + dept.substring(1).toLowerCase());
		
		// ✅ Save after validations
		Employee savedEmployeeResource = employeeService.saveEmployeeData(employeeResource);
		
		return ResponseEntity.status(HttpStatus.CREATED)
							 .header("Information", "data saved successfully")
							 .body(savedEmployeeResource);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Employee>> getEmployee(){
		List<Employee> employees = employeeService.getAllEmployee();
		return ResponseEntity.status(HttpStatus.OK)
							 .header("Info", "Data fetched successfully")
							 .body(employees);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable() Long id){
		
		Employee employeeById = employeeService.getEmployeeById(id);
		
		return ResponseEntity.ok(employeeById);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployeeById(@PathVariable() Long id){
		
		employeeService.deleteEmpById(id);
		
		return ResponseEntity.noContent().build();
		
		
	}
	
	@PutMapping("/{id}")  
	public ResponseEntity<Employee> updateEmployeeById(@PathVariable() Long id, @RequestBody Employee updatedEmployee){
		
		Employee updateEmployeeById = employeeService.updateEmployeeById(id, updatedEmployee);
		
		return ResponseEntity.status(HttpStatus.OK)
							 .header("Info", "Data updated succesfully")
							 .body(updateEmployeeById);
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> updateSpecificElement(@PathVariable() Long id, @RequestBody Map<String, Object> updateSpecificEle     ){
		Employee updateEmployee = employeeService.updateSpecificEle(id, updateSpecificEle);
		
		return ResponseEntity.ok(updateEmployee);
	}
	
	@PostMapping("/bulk")
	public ResponseEntity<List<Employee>> saveAllEmployee(@RequestBody List<Employee> listOfEmployees){
		
		List<Employee> savedAllEmployee = employeeService.saveAllEmployee(listOfEmployees);
		
		return ResponseEntity.status(HttpStatus.OK)
							 .header("Info", "Data saved Succesfully")
							 .body(savedAllEmployee);
	}
	
	@GetMapping("/count")
	public ResponseEntity<Long> getCout(){
		
		Long countOfEmp = employeeService.getCountOfEmp();
		
		return ResponseEntity.status(HttpStatus.OK)
							 .header("innfo", "Data retrived")
							 .body(countOfEmp);
	}
	
	@DeleteMapping("/deleteAll")
	public ResponseEntity<Void> delateAllEmp(){
		
		employeeService.deleteAllEmp();
		
		return ResponseEntity.noContent().build();
	}
}
