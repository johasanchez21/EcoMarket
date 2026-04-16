package com.example.EcoMarket.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.EcoMarket.model.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {

    @Query("SELECT u FROM Usuario u")
    List <Usuario> findAll();

    @Query("SELECT u FROM Usuario u WHERE u.rut = :rut")
    List <Usuario> findByRut(String rut);
}
