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
@Table(name = "calificacion")
@NoArgsConstructor
@AllArgsConstructor
public class Calificacion {
    @Id
    private int id;
    @Column(name = "calificacion", nullable = false)
    private Number calificacion;
    @Column(name = "reseña")
    private String reseña;
}
