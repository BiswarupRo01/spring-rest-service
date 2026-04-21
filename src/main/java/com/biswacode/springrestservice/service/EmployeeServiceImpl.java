package com.biswacode.springrestservice.service;

import com.biswacode.springrestservice.dao.EmployeeDAO;
import com.biswacode.springrestservice.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    EmployeeDAO employeeDAO;

    @Autowired
    public void setEmployeeDAO(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    @Override
    @Transactional
    public Employee save(Employee employee) {
        return employeeDAO.save(employee);
    }

    @Override
    public List<Employee> findAll() {
        return employeeDAO.findAll();
    }

    @Override
    public Employee findById(int id) {

        // handle the edge cases

        return employeeDAO.findById(id);
    }

    @Override
    @Transactional                                                              
    public void deleteById(int id) {

        employeeDAO.deleteById(id);

    }
}
