package com.example.EcoMarket.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "Cupones")
@NoArgsConstructor
@AllArgsConstructor
public class Cupon {
    @Id
    private int id;
    @Column(name = "cupon", nullable = false)
    private String cupon;
    @Column(name = "descuento", nullable = false)
    private float descuento;
}
