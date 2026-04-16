package com.example.EcoMarket.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "Envio")
@AllArgsConstructor
@NoArgsConstructor
public class Envio {
    @Id
    private int id;
    @Column(name = "idPedido")
    private int idPedido;
    @Column(name = "estado")
    private String estado;
}
