package com.example.examen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.examen.entities.Jugador;

public interface JugadorReopository extends JpaRepository<Jugador, Long>{
    
}
