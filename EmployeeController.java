package com.ems.controller;

import com.ems.dto.ApiResponse;
import com.ems.dto.EmployeeResponseDTO;
import com.ems.model.Employee;
import com.ems.model.Employee.EmployeeStatus;
import com.ems.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    // ─── POST /api/employees ──────────────────────────────────────
    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> createEmployee(
            @Valid @RequestBody Employee employee) {

        EmployeeResponseDTO created = employeeService.createEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Employee created successfully", created));
    }

    // ─── GET /api/employees ───────────────────────────────────────
    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponseDTO>>> getAllEmployees() {
        List<EmployeeResponseDTO> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(
                ApiResponse.success("Employees fetched successfully", employees));
    }

    // ─── GET /api/employees/{id} ──────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> getEmployeeById(
            @PathVariable Long id) {

        EmployeeResponseDTO employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(ApiResponse.success("Employee found", employee));
    }

    // ─── PUT /api/employees/{id} ──────────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {

        EmployeeResponseDTO updated = employeeService.updateEmployee(id, employee);
        return ResponseEntity.ok(ApiResponse.success("Employee updated successfully", updated));
    }

    // ─── DELETE /api/employees/{id} ───────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(ApiResponse.success("Employee deleted successfully", null));
    }

    // ─── PATCH /api/employees/{id}/status ────────────────────────
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> updateStatus(
            @PathVariable Long id,
            @RequestParam EmployeeStatus status) {

        EmployeeResponseDTO updated = employeeService.updateEmployeeStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Status updated", updated));
    }

    // ─── GET /api/employees/department/{dept} ─────────────────────
    @GetMapping("/department/{department}")
    public ResponseEntity<ApiResponse<List<EmployeeResponseDTO>>> getByDepartment(
            @PathVariable String department) {

        List<EmployeeResponseDTO> employees = employeeService.getEmployeesByDepartment(department);
        return ResponseEntity.ok(ApiResponse.success("Employees in department: " + department, employees));
    }

    // ─── GET /api/employees/status/{status} ───────────────────────
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<EmployeeResponseDTO>>> getByStatus(
            @PathVariable EmployeeStatus status) {

        List<EmployeeResponseDTO> employees = employeeService.getEmployeesByStatus(status);
        return ResponseEntity.ok(ApiResponse.success("Employees with status: " + status, employees));
    }

    // ─── GET /api/employees/search?name=John ──────────────────────
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<EmployeeResponseDTO>>> searchByName(
            @RequestParam String name) {

        List<EmployeeResponseDTO> employees = employeeService.searchEmployeesByName(name);
        return ResponseEntity.ok(ApiResponse.success("Search results for: " + name, employees));
    }

    // ─── GET /api/employees/salary-range?min=30000&max=80000 ──────
    @GetMapping("/salary-range")
    public ResponseEntity<ApiResponse<List<EmployeeResponseDTO>>> getBySalaryRange(
            @RequestParam Double min,
            @RequestParam Double max) {

        List<EmployeeResponseDTO> employees = employeeService.getEmployeesBySalaryRange(min, max);
        return ResponseEntity.ok(ApiResponse.success("Employees in salary range", employees));
    }

    // ─── GET /api/employees/departments ───────────────────────────
    @GetMapping("/departments")
    public ResponseEntity<ApiResponse<List<String>>> getAllDepartments() {
        return ResponseEntity.ok(
                ApiResponse.success("All departments", employeeService.getAllDepartments()));
    }

    // ─── GET /api/employees/analytics/department-count ────────────
    @GetMapping("/analytics/department-count")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getDeptWiseCount() {
        return ResponseEntity.ok(
                ApiResponse.success("Department wise count", employeeService.getDepartmentWiseCount()));
    }
}
