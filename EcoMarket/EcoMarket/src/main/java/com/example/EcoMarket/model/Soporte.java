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
@Table(name = "soporte")
@NoArgsConstructor
@AllArgsConstructor
public class Soporte {
    @Id
    private int id;
    @Column(name = "problema")
    private String problema;
    @Column(name = "descripcion")
    private String descripcion;
}
