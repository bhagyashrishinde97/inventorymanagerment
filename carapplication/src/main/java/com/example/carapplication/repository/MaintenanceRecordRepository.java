package com.example.carapplication.repository;

import com.example.carapplication.entity.MaintenanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaintenanceRecordRepository extends JpaRepository<MaintenanceRecord,Long> {
    List<MaintenanceRecord> findByCarId(Long carId);
}