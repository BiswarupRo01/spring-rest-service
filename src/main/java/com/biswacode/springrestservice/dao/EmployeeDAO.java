package com.biswacode.springrestservice.dao;

import com.biswacode.springrestservice.entity.Employee;

import java.util.List;

public interface EmployeeDAO {

    /**
     * Both creating and update using the same method.
     * If id == 0, create new entry, else update.
     * @param employee the Employee entity
     * @return The updated Employee entity
     */
    Employee save(Employee employee);

    /**
     * Gets all the Employees
     * @return List of Employee entities
     */
    List<Employee> findAll();

    /**
     * Gets the Employee by his ID
     * @param id the Employee ID
     * @return Retrieved employee
     */
    Employee findById(int id);

    /**
     * Deletes the Employee entry by ID
     * @param id the Employee ID
     */
    void deleteById(int id);
}
