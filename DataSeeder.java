package com.ems.config;

import com.ems.model.Employee;
import com.ems.model.Employee.EmployeeStatus;
import com.ems.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) {
        if (employeeRepository.count() == 0) {
            log.info("Seeding sample employee data...");
            employeeRepository.saveAll(List.of(
                Employee.builder()
                    .firstName("Arjun").lastName("Kumar")
                    .email("arjun.kumar@company.com").phoneNumber("9876543210")
                    .department("Engineering").designation("Software Engineer")
                    .salary(75000.0).dateOfJoining(LocalDate.of(2023, 6, 1))
                    .status(EmployeeStatus.ACTIVE).build(),

                Employee.builder()
                    .firstName("Priya").lastName("Sharma")
                    .email("priya.sharma@company.com").phoneNumber("9876543211")
                    .department("Engineering").designation("Senior Engineer")
                    .salary(120000.0).dateOfJoining(LocalDate.of(2021, 3, 15))
                    .status(EmployeeStatus.ACTIVE).build(),

                Employee.builder()
                    .firstName("Rahul").lastName("Verma")
                    .email("rahul.verma@company.com").phoneNumber("9876543212")
                    .department("HR").designation("HR Manager")
                    .salary(90000.0).dateOfJoining(LocalDate.of(2020, 1, 10))
                    .status(EmployeeStatus.ACTIVE).build(),

                Employee.builder()
                    .firstName("Sneha").lastName("Nair")
                    .email("sneha.nair@company.com").phoneNumber("9876543213")
                    .department("Finance").designation("Financial Analyst")
                    .salary(85000.0).dateOfJoining(LocalDate.of(2022, 7, 20))
                    .status(EmployeeStatus.ACTIVE).build(),

                Employee.builder()
                    .firstName("Vikram").lastName("Singh")
                    .email("vikram.singh@company.com").phoneNumber("9876543214")
                    .department("Sales").designation("Sales Executive")
                    .salary(60000.0).dateOfJoining(LocalDate.of(2023, 11, 5))
                    .status(EmployeeStatus.ON_LEAVE).build()
            ));
            log.info("✅ Sample data seeded successfully (5 employees)");
        }
    }
}
