package com.aerolinea.aerolineaapi.service;

import com.aerolinea.aerolineaapi.model.Pasajero;
import com.aerolinea.aerolineaapi.model.Vuelo;
import com.aerolinea.aerolineaapi.repository.PasajeroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasajeroService {

    private final PasajeroRepository pasajeroRepository;

    @Autowired
    public PasajeroService(PasajeroRepository pasajeroRepository) {
        this.pasajeroRepository = pasajeroRepository;
    }


    public List<Pasajero> findAll() {
        return pasajeroRepository.findAll();
    }

    public Pasajero save(Pasajero pasajero) {
        return pasajeroRepository.save((pasajero));
    }


    public Pasajero findById(Long id) {
        return pasajeroRepository.findById(id).orElse(null);
    }

    public Pasajero update(Long id, Pasajero datosNuevos) {
        Pasajero pasajeroExistente = findById(id);
        if (pasajeroExistente == null) {
            return null;
        }

        pasajeroExistente.setNombre(datosNuevos.getNombre());
        pasajeroExistente.setApellido(datosNuevos.getApellido());
        pasajeroExistente.setDocumento(datosNuevos.getDocumento());
        pasajeroExistente.setEmail(datosNuevos.getEmail());

        return pasajeroRepository.save(pasajeroExistente);
    }

    public void delete(Long id) {
        pasajeroRepository.deleteById(id);
    }
}
