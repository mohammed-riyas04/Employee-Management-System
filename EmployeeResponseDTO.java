package com.ems.dto;

import com.ems.model.Employee.EmployeeStatus;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

// ─── Response DTO ─────────────────────────────────────────────
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String department;
    private String designation;
    private Double salary;
    private LocalDate dateOfJoining;
    private EmployeeStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
