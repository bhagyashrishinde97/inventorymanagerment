package com.example.carapplication.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
@Entity
@Table(name = "maintenance_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate serviceDate;
    private String serviceCenter;
    private String description;
    private Double cost;
    private LocalDate nextServiceDueDate;

    @ManyToOne
    @JoinColumn(name = "car_id")
    private Car car;
}