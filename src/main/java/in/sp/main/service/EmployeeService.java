package in.sp.main.service;

import java.util.List;

import in.sp.main.entities.Employee;

public interface EmployeeService 
{
	public List<Employee> getAllEmployee();
	
	public void saveEmployee(Employee employee);
	
	public Employee updateEmployeeDetails(long id);

	public void deleteByid(long id);
}
