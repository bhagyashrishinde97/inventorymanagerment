package com.example.carapplication.service;

import com.example.carapplication.dto.CarRequestDTO;
import com.example.carapplication.dto.CarResponseDTO;

import java.util.List;

public interface CarService {
    CarResponseDTO createCar(CarRequestDTO request);
    CarResponseDTO getCarById(Long id);
    List<CarResponseDTO> getAllCars();
    CarResponseDTO updateCar(Long id, CarRequestDTO request);
    void deleteCar(Long id);
}

