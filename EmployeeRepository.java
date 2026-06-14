package com.ems.repository;

import com.ems.model.Employee;
import com.ems.model.Employee.EmployeeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find by email
    Optional<Employee> findByEmail(String email);

    // Check email exists
    boolean existsByEmail(String email);

    // Find by department
    List<Employee> findByDepartment(String department);

    // Find by status
    List<Employee> findByStatus(EmployeeStatus status);

    // Find by designation
    List<Employee> findByDesignation(String designation);

    // Search by name (first or last) - case insensitive
    @Query("SELECT e FROM Employee e WHERE " +
           "LOWER(e.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR " +
           "LOWER(e.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> searchByName(@Param("name") String name);

    // Get all distinct departments
    @Query("SELECT DISTINCT e.department FROM Employee e")
    List<String> findAllDepartments();

    // Count by department
    @Query("SELECT e.department, COUNT(e) FROM Employee e GROUP BY e.department")
    List<Object[]> countByDepartment();

    // Find by salary range
    @Query("SELECT e FROM Employee e WHERE e.salary BETWEEN :minSalary AND :maxSalary")
    List<Employee> findBySalaryRange(@Param("minSalary") Double minSalary,
                                      @Param("maxSalary") Double maxSalary);
}
