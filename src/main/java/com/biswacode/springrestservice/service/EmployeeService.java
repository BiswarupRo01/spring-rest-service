package com.biswacode.springrestservice.service;

import com.biswacode.springrestservice.entity.Employee;

import java.util.List;

public interface EmployeeService {

    /**
     * Create and update
     * @return Updated Employee
     */
    Employee save(Employee employee);

    /**
     * Read all Employees
     * @return List of Employees
     */
    List<Employee> findAll();

    /**
     * Find a single Employee by ID
     * @param id The Employee ID
     * @return The retrieved Employee
     */
    Employee findById(int id);

    /**
     * Delete the Employee against an ID
     * @param id the Employee ID
     */
    void deleteById(int id);
}
