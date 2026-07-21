package xyz.javaguides.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import xyz.javaguides.api.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
    
}
