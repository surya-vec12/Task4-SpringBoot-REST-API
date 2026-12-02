package com.rabtech.employee.controller;
import com.rabtech.employee.entity.Employee;
import com.rabtech.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/employees")
@CrossOrigin(origins="http://localhost:5173")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service){this.service=service;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Employee create(@Valid @RequestBody Employee e){return service.create(e);}
    @GetMapping public List<Employee> all(){return service.findAll();}
    @GetMapping("/{id}") public Employee one(@PathVariable Long id){return service.findById(id);}
    @PutMapping("/{id}") public Employee update(@PathVariable Long id,@Valid @RequestBody Employee e){return service.update(id,e);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
