package in.sp.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import in.sp.main.entities.Employee;
import in.sp.main.service.EmployeeService;

@Controller
public class EmployeeController 
{
	@Autowired
	private EmployeeService employeeService; 
	
	//display list of employees
	@GetMapping("/")
	public String viewHomePage(Model model)
	{
		model.addAttribute("listEmployee", employeeService.getAllEmployee());
		return "index";
	}
	
	@GetMapping("/shownewEmployeeForm")
	public String shownewEmployeeForm(Model model)
	{
		//create model attribute to bind form data
		Employee employee = new Employee();
		model.addAttribute("employee", employee);
		return "new_employee";
	}
	
	@PostMapping("/saveEmployee")
	public String saveEmployee(@ModelAttribute("employee") Employee employee)
	{
		//save employee to database
		employeeService.saveEmployee(employee);
		return "redirect:/";
	}
	
	@GetMapping("/showFormForUpdate/{id}")
	public String showFormForUpdate(@PathVariable (value="id") long id, Model model)
	{
		// update Employee from the service
		Employee employee = employeeService.updateEmployeeDetails(id);
		
		// set employee as a model attribute to pre-populate the form
		model.addAttribute("employee", employee);
		return "update_employee";
	}
	
	@GetMapping("/deleteEmployee/{id}")
	public String deleteEmployee(@PathVariable (value = "id") long id)
	{
		// call delete employee method
		this.employeeService.deleteByid(id);
		return "redirect:/";
	}
	
	
}
