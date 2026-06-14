package com.ems.service;

import com.ems.dto.EmployeeResponseDTO;
import com.ems.model.Employee;
import com.ems.model.Employee.EmployeeStatus;

import java.util.List;
import java.util.Map;

public interface EmployeeService {

    // CRUD Operations
    EmployeeResponseDTO createEmployee(Employee employee);
    EmployeeResponseDTO getEmployeeById(Long id);
    List<EmployeeResponseDTO> getAllEmployees();
    EmployeeResponseDTO updateEmployee(Long id, Employee employee);
    void deleteEmployee(Long id);

    // Search & Filter
    List<EmployeeResponseDTO> getEmployeesByDepartment(String department);
    List<EmployeeResponseDTO> getEmployeesByStatus(EmployeeStatus status);
    List<EmployeeResponseDTO> searchEmployeesByName(String name);
    List<EmployeeResponseDTO> getEmployeesBySalaryRange(Double min, Double max);

    // Update Status
    EmployeeResponseDTO updateEmployeeStatus(Long id, EmployeeStatus status);

    // Analytics
    List<String> getAllDepartments();
    Map<String, Long> getDepartmentWiseCount();
}
