package org.ManagementPages;

import java.util.List;

public interface EmployeeService {

	int addEmployee(Employee emp);
	Employee searchEmployee(Integer empId);
	
	int updateEmployee(UpdateEmployee emp);
	
	int deleteEmployee(Integer empId);
	
	List<Employee> viewEmployee();
}
