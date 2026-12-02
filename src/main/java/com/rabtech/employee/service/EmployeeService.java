package com.rabtech.employee.service;
import com.rabtech.employee.entity.Employee;
import com.rabtech.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class EmployeeService {
    private final EmployeeRepository repository;
    public EmployeeService(EmployeeRepository repository){this.repository=repository;}
    public Employee create(Employee employee){
        if(repository.existsByEmail(employee.getEmail())) throw new IllegalArgumentException("Email already exists");
        return repository.save(employee);
    }
    public List<Employee> findAll(){return repository.findAll();}
    public Employee findById(Long id){return repository.findById(id).orElseThrow(()->new EmployeeNotFoundException(id));}
    public Employee update(Long id, Employee input){
        Employee current=findById(id);
        current.setName(input.getName()); current.setEmail(input.getEmail()); current.setSalary(input.getSalary());
        return repository.save(current);
    }
    public void delete(Long id){repository.delete(findById(id));}
}
