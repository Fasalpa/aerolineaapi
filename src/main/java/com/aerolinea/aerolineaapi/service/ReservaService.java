package com.aerolinea.aerolineaapi.service;

import com.aerolinea.aerolineaapi.dto.ReservaRequestDTO;
import com.aerolinea.aerolineaapi.dto.ReservaResponseDTO;
import com.aerolinea.aerolineaapi.model.ClaseAsiento;
import com.aerolinea.aerolineaapi.model.Pasajero;
import com.aerolinea.aerolineaapi.model.Reserva;
import com.aerolinea.aerolineaapi.model.Vuelo;
import com.aerolinea.aerolineaapi.repository.PasajeroRepository;
import com.aerolinea.aerolineaapi.repository.ReservaRepository;
import com.aerolinea.aerolineaapi.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final PasajeroRepository pasajeroRepository;
    private final VueloRepository vueloRepository;

    @Autowired
    public ReservaService(ReservaRepository reservaRepository,
                          PasajeroRepository pasajeroRepository,
                          VueloRepository vueloRepository) {

        this.reservaRepository = reservaRepository;
        this.pasajeroRepository = pasajeroRepository;
        this.vueloRepository = vueloRepository;
    }

    public List<ReservaResponseDTO> findAll() {
        return reservaRepository.findAll().stream().map(ReservaResponseDTO::desde).collect(Collectors.toList());
    }

    public ReservaResponseDTO findById(Long id) {
        return reservaRepository.findById(id).map(ReservaResponseDTO::desde).orElse(null);
    }

    public ReservaResponseDTO save(ReservaRequestDTO dto) {
        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);

        if (pasajero == null || vuelo == null) {
            return null;

        }

        Reserva reserva = new Reserva();
        reserva.setFechaReserva(dto.getFechaReserva());
        reserva.setClase(ClaseAsiento.valueOf(dto.getClase()));
        reserva.setPasajero(pasajero);
        reserva.setVuelo(vuelo);

        Reserva guardada = reservaRepository.save(reserva);
        return ReservaResponseDTO.desde(guardada);
    }

    public ReservaResponseDTO update(Long id, ReservaRequestDTO dto) {
        Reserva reservaExistente = reservaRepository.findById(id).orElse(null);
        if (reservaExistente == null) {
            return null;

        }

        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);

        if (pasajero == null || vuelo == null) {
            return null;
        }

        reservaExistente.setFechaReserva(dto.getFechaReserva());
        reservaExistente.setClase(ClaseAsiento.valueOf(dto.getClase()));
        reservaExistente.setPasajero(pasajero);
        reservaExistente.setVuelo(vuelo);

        Reserva actualizada = reservaRepository.save(reservaExistente);
        return ReservaResponseDTO.desde(actualizada);
    }

    public void delete(Long id) {
        reservaRepository.deleteById(id);
    }
}