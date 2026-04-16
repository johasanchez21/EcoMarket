package com.example.EcoMarket.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Carrito")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Carrito {
    @Id
    private int id;
    @Column(name = "idProducto", nullable = false)
    private int idProducto;
    @Column(name =  "NombreProducto", nullable = false)
    private String NombreProducto;
    @Column(name = "cantidad", nullable = false)
    private int cantidad;
    @Column(name = "idDescuento")
    private int idDescuento;
    @Column(name = "descuento")
    private float descuento;
    @Column(name = "total", nullable = false)
    private int total;
}
