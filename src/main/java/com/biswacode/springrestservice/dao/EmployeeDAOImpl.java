package com.biswacode.springrestservice.dao;

import com.biswacode.springrestservice.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO{

    EntityManager entityManager;

    @Autowired
    public EmployeeDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Employee save(Employee employee) {

        // save or update the Employee
        // new entry if id == 0
        // else update entry

        Employee dbEmployee = entityManager.merge(employee);

        return dbEmployee;
    }

    @Override
    public List<Employee> findAll() {

        // Query to get the list of all Employees
        TypedQuery<Employee> query = entityManager.createQuery("FROM Employee", Employee.class);

        return query.getResultList();
    }

    @Override
    public Employee findById(int id) {

        Employee dbEmployee = entityManager.find(Employee.class, id);

        return dbEmployee;
    }

    @Override
    public void deleteById(int id) {

        Employee dbEmployee = findById(id);

        entityManager.remove(dbEmployee);
    }
}
