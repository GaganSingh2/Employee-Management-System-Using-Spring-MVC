package org.ManagementPages;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	
	@Autowired
	private EmployeeJDBC employeeJDBC;
	
	@Override
	public int addEmployee(Employee emp) {
		
		//Call EmployeeJDBC Task
		
		return employeeJDBC.saveEmployee(emp); 
	}
	
	@Override
	public Employee searchEmployee(Integer empId) {
		return employeeJDBC.searchEmployee(empId);
	}

	@Override
	public int updateEmployee(UpdateEmployee emp) {
		return employeeJDBC.updateEmployee(emp);
	}
	
	@Override
	public int deleteEmployee(Integer empId) {
		return employeeJDBC.deleteEmployee(empId);
	}
	
	@Override
	public List<Employee> viewEmployee(){
		return employeeJDBC.viewEmployee();
	}
}

/*
 * In This Implementation we perform all
 * Business logic like salary>0
 * Validation like email and password
 * Calls DAO

 */