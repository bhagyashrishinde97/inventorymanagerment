package com.example.carapplication.service;

import com.example.carapplication.dto.CarRequestDTO;
import com.example.carapplication.dto.CarResponseDTO;
import com.example.carapplication.entity.Car;
import com.example.carapplication.entity.Department;
import com.example.carapplication.entity.Employee;
import com.example.carapplication.exception.ResourceNotFoundException;
import com.example.carapplication.repository.CarRepository;
import com.example.carapplication.repository.DepartmentRepository;
import com.example.carapplication.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CarServiceImpl implements CarService{
    private final CarRepository carRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public CarResponseDTO createCar(CarRequestDTO request) {

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        Employee employee = null;
        if (request.getAssignedEmployeeId() != null) {
            employee = employeeRepository.findById(request.getAssignedEmployeeId())
                    .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        }

        Car car = Car.builder()
                .registrationNumber(request.getRegistrationNumber())
                .brand(request.getBrand())
                .model(request.getModel())
                .engine(request.getEngine())
                .horsepower(request.getHorsepower())
                .modelYear(request.getModelYear())
                .department(department)
                .assignedEmployee(employee)
                .build();

        return mapToDto(carRepository.save(car));
    }

    @Override
    public CarResponseDTO getCarById(Long id) {
        return mapToDto(carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found")));
    }

    @Override
    public List<CarResponseDTO> getAllCars() {
        return carRepository.findAll().stream().map(this::mapToDto).toList();
    }

    @Override
    public CarResponseDTO updateCar(Long id, CarRequestDTO request) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found"));

        car.setBrand(request.getBrand());
        car.setModel(request.getModel());
        car.setEngine(request.getEngine());
        car.setHorsepower(request.getHorsepower());
        car.setModelYear(request.getModelYear());

        return mapToDto(carRepository.save(car));
    }

    @Override
    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }

    private CarResponseDTO mapToDto(Car car) {
        return CarResponseDTO.builder()
                .id(car.getId())
                .registrationNumber(car.getRegistrationNumber())
                .brand(car.getBrand())
                .model(car.getModel())
                .engine(car.getEngine())
                .horsepower(car.getHorsepower())
                .modelYear(car.getModelYear())
                .departmentId(car.getDepartment() != null ? car.getDepartment().getId() : null)
                .departmentName(car.getDepartment() != null ? car.getDepartment().getName() : null)
                .assignedEmployeeId(car.getAssignedEmployee() != null ? car.getAssignedEmployee().getId() : null)
                .assignedEmployeeName(car.getAssignedEmployee() != null ? car.getAssignedEmployee().getName() : null)
                .build();
    }
}

