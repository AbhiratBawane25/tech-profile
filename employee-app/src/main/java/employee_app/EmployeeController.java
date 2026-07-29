package employee_app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController
{
    @GetMapping("/")
    public String home()
    {
        return "Hello , Welcome to the Tech World !";
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees()
    {
        return List.of(
          new Employee(1,"Abhirat","Devops Enginner"),
          new Employee(2,"Rahul","Java Developer"),
          new Employee(3,"Ajay","Cloud Enginner")
        );
    }
}
