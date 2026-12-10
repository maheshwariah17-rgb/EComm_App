package com.dcl.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Payment {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer PaymentId;

    private String PaymentMethod;

    private String PaymentStatus;

    private Double PaymentAmount;

    private String TransactionId;

    private LocalDateTime PaymentDate;

    @OneToOne
    @JoinColumn(name = "Order_Id")
    private Orders orders;
    
    
}
