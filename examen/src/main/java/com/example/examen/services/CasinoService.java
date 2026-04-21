package com.example.examen.services;

import java.time.LocalDate;
import java.util.Random;

import com.example.examen.entities.Jugador;
import com.example.examen.entities.Partida;
import com.example.examen.entities.Tiro;
import com.example.examen.enums.EstadoPartida;
import com.example.examen.repositories.JugadorReopository;
import com.example.examen.repositories.PartidaRepository;
import com.example.examen.repositories.TiroRepository;

public class CasinoService {
    private JugadorReopository jugadorReopository;
    private PartidaRepository partidaRepository;
    private TiroRepository tiroRepository;

    public CasinoService (JugadorReopository jugadorReopository,
                          PartidaRepository partidaRepository,
                          TiroRepository tiroRepository 
    ) {
        this.jugadorReopository = jugadorReopository;
        this.partidaRepository = partidaRepository;
        this.tiroRepository = tiroRepository;
    }
    
    public Partida inciarPartida(Long jugadorId, double apuesta) {
        Jugador jugador = jugadorReopository.findById(jugadorId)
        .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Double saldo = jugador.getSaldo();
        
        if(jugador.getActivo() == true && saldo >= apuesta) {
            saldo = jugador.getSaldo() - apuesta;
            jugador.setSaldo(saldo);

            Partida partida = new Partida();
            partida.setFecha(LocalDate.now());
            partida.setEstado(EstadoPartida.EN_JUEGO);
            partida.setJugador(jugador);
            partida.setApuesta(apuesta);

            return partidaRepository.save(partida);
        } else {
            throw new RuntimeException("No se pudo crear la partida");
        }        
    }

    public Tiro realizarTiro (Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId)
        .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        Jugador jugador = jugadorReopository.findById(partida.getJugador().getId())
        .orElseThrow(() -> new RuntimeException("Hubo un problema al recuperar la id de jugador"));
        
        Random random = new Random();
        Integer valorDado1;
        Integer valorDado2;
        Integer suma;

        Tiro tiro = new Tiro();
        boolean fin = false;


        while (fin) {
            valorDado1 = random.nextInt(6) + 1;
            valorDado2 = random.nextInt(6) + 1;
            suma = valorDado1 + valorDado2;

            if (suma == 7 || suma == 1) {
                tiro.setValorDado1(valorDado1);
                tiro.setValorDado2(valorDado2);
                tiro.setSuma(suma);
                tiro.setEsGanador(true);
                
                jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta()*2));
                partida.setEstado(EstadoPartida.FINALIZADA);

                fin = true;
            } else if (suma == 2 || suma == 3 || suma == 12) {
                tiro.setValorDado1(valorDado1);
                tiro.setValorDado2(valorDado2);
                tiro.setSuma(suma);
                tiro.setEsGanador(false);
                
                partida.setEstado(EstadoPartida.FINALIZADA);

                fin = true;
            }
        }

        return tiroRepository.save(tiro);
    }

    public Partida finalizarManual(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId)
        .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        partida.setEstado(EstadoPartida.FINALIZADA);

        return partidaRepository.save(partida);
    }

    public Jugador añadirSaldo(Long jugadorId, double monto) {
        Jugador jugador = jugadorReopository.findById(jugadorId)
        .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Double saldo = jugador.getSaldo();

        jugador.setSaldo(saldo + monto);

        return jugadorReopository.save(jugador);
    }
}
