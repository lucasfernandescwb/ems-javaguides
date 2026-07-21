package xyz.javaguides.api.service;

import java.util.List;

import xyz.javaguides.api.dto.EmployeeDto;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmployeeById(Long employeeId);
    List<EmployeeDto> getAllEmployees();
    EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmploye);
    void deleteEmployee(Long employeeId);
}
