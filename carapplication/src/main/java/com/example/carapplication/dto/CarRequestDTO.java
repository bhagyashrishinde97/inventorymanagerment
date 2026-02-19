package com.example.carapplication.dto;

import jdk.jfr.DataAmount;
import lombok.Data;

@Data
public class CarRequestDTO {
    private String registrationNumber;
    private String brand;
    private String model;
    private String engine;
    private Integer horsepower;
    private Integer modelYear;
    private Long departmentId;
    private Long assignedEmployeeId;
}
