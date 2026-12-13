package in.sp.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Employee;
import in.sp.main.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService
{
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public List<Employee> getAllEmployee()
	{
		return employeeRepository.findAll();
	}

	@Override
	public void saveEmployee(Employee employee) 
	{
		 this.employeeRepository.save(employee);
	}

	@Override
	public Employee updateEmployeeDetails(long id)
	{
		Optional<Employee> optional = employeeRepository.findById(id);
		Employee employee = null;
		if(optional.isPresent())
		{
			employee = optional.get();
		} else
		{
			throw new RuntimeException("Employee not found by id: "+id);
		}
		return employee;
	}

	@Override
	public void deleteByid(long id)
	{
		this.employeeRepository.deleteById(id);
	}

}
