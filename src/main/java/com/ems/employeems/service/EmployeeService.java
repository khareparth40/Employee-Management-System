package com.ems.employeems.service;

import com.ems.employeems.dto.EmployeeDTO;
import com.ems.employeems.entity.Employee;
import com.ems.employeems.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public EmployeeService(EmployeeRepository employeeRepository,
                           PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // CREATE
    public ResponseEntity<EmployeeDTO> createEmployee(EmployeeDTO dto) {

        if (employeeRepository.existsByEmail(dto.getEmail())) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        Employee employee = dtoToEntity(dto);


        employee.setPassword(passwordEncoder.encode(dto.getPassword()));

        Employee savedEmployee = employeeRepository.save(employee);

        return new ResponseEntity<>(entityToDto(savedEmployee), HttpStatus.CREATED);
    }

    // UPDATE
    public ResponseEntity<EmployeeDTO> updateEmployee(Long empId, EmployeeDTO dto) {
        return employeeRepository.findById(empId)
                .map(existing -> {
                    existing.setEmpName(dto.getEmpName());
                    existing.setEmpAddress(dto.getEmpAddress());
                    existing.setMobileNumber(dto.getMobileNumber());

                    Employee updated = employeeRepository.save(existing);
                    return new ResponseEntity<>(entityToDto(updated), HttpStatus.OK);
                })
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // GET ALL
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        List<EmployeeDTO> employees = employeeRepository.findAll()
                .stream()
                .map(this::entityToDto)
                .collect(Collectors.toList());

        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    // GET BY ID
    public ResponseEntity<EmployeeDTO> getEmployeeById(Long empId) {
        return employeeRepository.findById(empId)
                .map(employee -> new ResponseEntity<>(entityToDto(employee), HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // DELETE
    public ResponseEntity<Void> deleteEmployee(Long empId) {
        if (!employeeRepository.existsById(empId)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        employeeRepository.deleteById(empId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // DTO → ENTITY
    private Employee dtoToEntity(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setEmpName(dto.getEmpName());
        employee.setEmpAddress(dto.getEmpAddress());
        employee.setMobileNumber(dto.getMobileNumber());
        employee.setEmail(dto.getEmail());
        return employee;
    }

    // ENTITY → DTO
    private EmployeeDTO entityToDto(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setEmpId(employee.getEmpId());
        dto.setEmpName(employee.getEmpName());
        dto.setEmpAddress(employee.getEmpAddress());
        dto.setMobileNumber(employee.getMobileNumber());
        dto.setEmail(employee.getEmail());
        return dto;
    }
}


