package com.example.carapplication.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CarResponseDTO {
    private Long id;
    private String registrationNumber;
    private String brand;
    private String model;
    private String engine;
    private Integer horsepower;
    private Integer modelYear;

    private Long departmentId;
    private String departmentName;

    private Long assignedEmployeeId;
    private String assignedEmployeeName;
}

