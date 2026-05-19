package com.example.task.empmg.controller;

import com.example.task.empmg.model.Employee;
import com.example.task.empmg.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {
    @Autowired
    private EmployeeRepository employeeRepository;

    // 2. Create Employee (CREATE) -> POST /employees
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // 3. Display All Employees (READ) -> GET /employees/displayAll
    @GetMapping("/displayAll")
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // 4. Display Employee by ID (READ) -> GET /employees/display/{employeeId}
    @GetMapping("/display/{employeeId}")
    public Optional<Employee> getEmployeeById(@PathVariable String employeeId) {
        return employeeRepository.findById(employeeId);
    }

    // 5. Update Employee Details (UPDATE) -> PUT /employees/update/{employeeId}
    @PutMapping("/update/{employeeId}")
    public Employee updateEmployee(@PathVariable String employeeId, @RequestBody Employee updatedDetails) {
        return employeeRepository.findById(employeeId)
                .map(employee -> {
                    employee.setEmployeeName(updatedDetails.getEmployeeName());
                    employee.setEmployeeEmail(updatedDetails.getEmployeeEmail());
                    employee.setLocation(updatedDetails.getLocation());
                    return employeeRepository.save(employee);
                }).orElseGet(() -> {
                    updatedDetails.setEmployeeId(employeeId);
                    return employeeRepository.save(updatedDetails);
                });
    }

    // 6. Delete Employee (DELETE) -> DELETE /employees/delete/{employeeId}
    @DeleteMapping("/delete/{employeeId}")
    public String deleteEmployee(@PathVariable String employeeId) {
        if (employeeRepository.existsById(employeeId)) {
            employeeRepository.deleteById(employeeId);
            return "Employee with ID " + employeeId + " deleted successfully.";
        }
        return "Employee not found.";
    }
}
