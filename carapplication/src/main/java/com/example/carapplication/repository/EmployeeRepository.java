package com.example.carapplication.repository;

import com.example.carapplication.entity.Car;
import com.example.carapplication.entity.Employee;
import com.example.carapplication.entity.MaintenanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
