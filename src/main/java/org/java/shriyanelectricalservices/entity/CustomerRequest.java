package org.java.shriyanelectricalservices.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "customer_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phoneNumber;

    private String location;

    @Column(length = 1000)
    private String message;

    private String pinCode;

    private LocalDateTime availableTime;

    @Column(nullable = false)
    private String status = "Pending"; // Default

    private long amount;
}