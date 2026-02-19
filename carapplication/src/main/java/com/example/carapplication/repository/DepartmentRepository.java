package com.example.carapplication.repository;

import com.example.carapplication.entity.Car;
import com.example.carapplication.entity.Department;
import com.example.carapplication.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Long> {
}
