package com.biswacode.springrestservice.rest;

import com.biswacode.springrestservice.entity.Employee;
import com.biswacode.springrestservice.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    EmployeeService employeeService;
    JsonMapper jsonMapper;

    @Autowired
    public void setEmployeeService(EmployeeService employeeService, JsonMapper jsonMapper) {
        this.employeeService = employeeService;
        this.jsonMapper = jsonMapper;
    }

    // perform all CRUD operations using HTTP methods over REST APIs

    // for creating new employee
    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee employee) {

        // just in case the client passes as id in the request body ... set id = 0
        // this is to force save a new item
        employee.setId(0);
//        employee.setId(null);

        Employee dbEmployee = employeeService.save(employee);

        return dbEmployee;
    }

    // read a list of employees
    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {

        return employeeService.findAll();
    }

    // read a single employee
    @GetMapping("/employees/{employeeId}")
    public Employee getEmployeeById(@PathVariable int employeeId) {

        return employeeService.findById(employeeId);
    }

    // update an entire employee (all the fields)
    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee employee) {

        return employeeService.save(employee);
    }

    // update partial fields in an employee
    @PatchMapping("/employees/{employeeId}")
    public Employee updateEmployee(@PathVariable int employeeId, @RequestBody Map<String, Object> patchPayload) {

        Employee tempEmployee = employeeService.findById(employeeId);

        // throw exception if null
        if (tempEmployee == null) {
            throw new RuntimeException("Employee not found - " +  employeeId);
        }

        // throw exception if request body updates contain id
        if (patchPayload.containsKey("id")) {
            throw new RuntimeException("Employee id not allowed in request body - " + employeeId);
        }

        // apply the partial updates to the existing employee object
        Employee patchedEmployee = jsonMapper.updateValue(tempEmployee, patchPayload);

        // finally save the patched value and return the updated entry
        return employeeService.save(patchedEmployee);
    }

    // delete employee against an id
    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId) {

        // find the employee
        Employee tempEmployee = employeeService.findById(employeeId);

        // throw exception if employee doesn't exist
        if (tempEmployee == null) {
            throw new RuntimeException("Employee not found - " +  employeeId);
        }

        employeeService.deleteById(employeeId);

        return "Employee deleted. ID: " + employeeId;
    }
}
