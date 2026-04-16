package com.example.EcoMarket.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Tiendas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tienda {
    @Id
    private int id;
    @Column(name = "ubicacion", nullable = false)
    private String ubicacion;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "horario", nullable = false)
    private Number horario;
}
