package org.ManagementPages;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyController {

	@Autowired
	private EmployeeService employeeService;
	
	//Add Employee
	@PostMapping("/addEmployee")
	public ModelAndView saveEmployee(@ModelAttribute Employee employee, ModelAndView view) {
		
		
		
		//Prepare Response or Bind Response
		try {
			//Call Service to Save Employee Details
			employeeService.addEmployee(employee);
			view.addObject("employee",employee);
			view.setViewName("AddSuccessEmp.jsp");
		}
		
		catch(DuplicateKeyException e){
			view.addObject("error","Record Already Had Been Store in DB!");
			view.setViewName("AddUnsuccessEmp.jsp");
			
		}
		return view;
	}
	
	
	
	//Search Employee Using ID
	@PostMapping("/searchEmployee")
	public ModelAndView searchEmployee(@ModelAttribute SearchEmployee search) {
		//Call Service to Search Employee Details
		Employee emp = employeeService.searchEmployee(search.getEmpId());
		

		ModelAndView view = new ModelAndView();
		view.addObject("employee",emp);
		view.setViewName("SearchSuccessEmp.jsp");
		return  view;
	}
	
	
	//Update Employee Using ID
	@PostMapping("/updateEmployee")
	public ModelAndView updateEmployee(@ModelAttribute UpdateEmployee update, ModelAndView view) {
		//Call Service to Update Employee Details
		int cnt = employeeService.updateEmployee(update);
		
		if(cnt==1) {
			view.addObject("employee",update);
			view.setViewName("UpdateSucessEmp.jsp");
			
			return view;
		}
		else {
			view.addObject("error", "Employee not found. Update failed.");
			view.setViewName("UpdateUnsuccessEmp.jsp");
			return view;
		}
	}
	
	//Delete Employee Using Id
	@PostMapping("/deleteEmployee")
	public ModelAndView deleteEmployee(@ModelAttribute DeleteEmployee delete, ModelAndView view) {
		//Call Service to Delete Employee Details
		int cnt = employeeService.deleteEmployee(delete.getEmpId());
		
		if(cnt==1) {
			view.addObject("employee",delete);
			view.setViewName("DeleteSuccessEmp.jsp");
			
			return view;
		}
		else {
			view.addObject("error","Employee not found. Delete Failed.");
			view.setViewName("DeleteUnsuccessEmp.jsp");
			return view;
		}
	}
	
	
	//Display All The Employee
	@GetMapping("/viewemp")
	public ModelAndView viewEmployee() {
		//Call Service to Return Employee Details
		List<Employee> li = employeeService.viewEmployee();
		
		ModelAndView view = new ModelAndView();
		
		view.addObject("empList",li);
		view.setViewName("ViewSucessEmp.jsp");
		
		return view;
	}
}












