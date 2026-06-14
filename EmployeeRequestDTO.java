package com.ems.dto;

import com.ems.model.Employee.EmployeeStatus;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

// ─── Request DTO ─────────────────────────────────────────────
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class EmployeeRequestDTO {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Department is required")
    private String department;

    @NotBlank(message = "Designation is required")
    private String designation;

    @NotNull(message = "Salary is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private Double salary;

    @NotNull(message = "Date of joining is required")
    private LocalDate dateOfJoining;

    private EmployeeStatus status;
}
