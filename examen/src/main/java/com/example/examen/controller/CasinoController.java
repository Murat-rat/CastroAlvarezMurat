package com.example.examen.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.examen.entities.Jugador;
import com.example.examen.entities.Partida;
import com.example.examen.entities.Tiro;
import com.example.examen.services.CasinoService;

@RestController
@RequestMapping("/casino")
public class CasinoController {

    private final CasinoService casinoService;

    public CasinoController(CasinoService casinoService) {
        this.casinoService = casinoService;
    }

    @PostMapping("/crearPartida/{jugadorId}/{apuesta}")
    public Partida iniciarPartida(@PathVariable Long jugadorId, @PathVariable double apuesta) {
        return casinoService.inciarPartida(jugadorId, apuesta);
    }

    @PostMapping("/crearPartida/{partidaId}")
    public Tiro realizarTiro(@PathVariable Long partidaId) {
        return casinoService.realizarTiro(partidaId);
    }
    
    @PutMapping("/crearPartida/{partidaId}")
    public Partida finalizarManual(@PathVariable Long partidaId) {
        return casinoService.finalizarManual(partidaId);
    }

    @PutMapping("/crearPartida/{jugadorId}/{monto}")
    public Jugador añadirSaldo(@PathVariable Long jugadorId, @PathVariable double monto) {
        return casinoService.añadirSaldo(jugadorId, monto);
    }
}
