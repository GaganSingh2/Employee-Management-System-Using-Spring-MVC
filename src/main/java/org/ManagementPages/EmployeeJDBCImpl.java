package org.ManagementPages;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeJDBCImpl implements EmployeeJDBC{

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public int saveEmployee(Employee emp) {
		String sql = "INSERT INTO employee(empId,empName,email,salary,department,joiningDate) VALUES(?,?,?,?,?,?)";
		int cnt = jdbcTemplate.update(sql,
				emp.getEmpId(),
				emp.getEmpName(),
				emp.getEmail(),
				emp.getSalary(),
				emp.getDepartment(),
				emp.getJoiningDate());
		return cnt;
	}
	
	@Override
	public Employee searchEmployee(Integer empId) {
		String sql = "SELECT * FROM employee WHERE empId=?";
		
		List<Employee> li =  jdbcTemplate.query(sql,
				new Object[] {empId},
				(rs,rowNum)->{
					Employee emp = new Employee();
					emp.setEmpId(rs.getInt("empId"));
					emp.setEmpName(rs.getString("empName"));
					emp.setEmail(rs.getString("email"));
					emp.setSalary(rs.getDouble("salary"));
					emp.setDepartment(rs.getString("department"));
					emp.setJoiningDate(rs.getDate("joiningDate").toLocalDate());
					
					return emp;
				}
			);
		return li.isEmpty()?null:li.get(0);
	}
	
	@Override
	public int updateEmployee(UpdateEmployee emp) {
		String sql = "UPDATE employee SET salary=?, department=? WHERE empId=?";
		
		int count = jdbcTemplate.update(sql,
				emp.getSalary(),
				emp.getDepartment(),
				emp.getEmpId());
		return count;
	}
	
	@Override
	public int deleteEmployee(Integer empId) {
		
		String sql = "DELETE FROM employee WHERE empId=?";
		
		return jdbcTemplate.update(sql,empId);
	}
	
	@Override
	public List<Employee> viewEmployee() {
		String sql = "SELECT * FROM employee";
		
		List<Employee> li =  jdbcTemplate.query(sql,
				(rs,rowNum)->{
					Employee emp = new Employee();
					emp.setEmpId(rs.getInt("empId"));
					emp.setEmpName(rs.getString("empName"));
					emp.setEmail(rs.getString("email"));
					emp.setSalary(rs.getDouble("salary"));
					emp.setDepartment(rs.getString("department"));
					emp.setJoiningDate(rs.getDate("joiningDate").toLocalDate());
					
					return emp;
				}
			);
		return li.isEmpty()? null: li;
	}
}


/*
 * This implementation Class is Used for
 * Database Interaction and perform CRUD Operation
 * Used Spring JDBC
 * No Business Logic
 */