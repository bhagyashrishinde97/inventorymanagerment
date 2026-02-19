package com.example.carapplication.repository;

import com.example.carapplication.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car,Long> {
    List<Car> findByDepartmentId(Long departmentId);
    List<Car> findByAssignedEmployeeId(Long employeeId);
}
