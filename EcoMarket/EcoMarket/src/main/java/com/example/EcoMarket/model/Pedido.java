package com.example.EcoMarket.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "Pedidos")
@AllArgsConstructor
@NoArgsConstructor
public class Pedido {
    @Id
    private int id;
    @Column(name = "fecha", nullable = false)
    private Date fecha;
    @Column(name = "estado", nullable = false)
    private String estado;
    @Column(name = "total", nullable = false)
    private Number total;
    @Column(name = "usuarioId", nullable = false)
    private int usuarioId;
    @Column(name = "nombreUsuario", nullable = false)
    private String nombreUsuario;
    @Column(name = "idTienda", nullable = false)
    private int idTienda;
    @Column(name = "Tienda", nullable = false)
    private String Tienda;
}
