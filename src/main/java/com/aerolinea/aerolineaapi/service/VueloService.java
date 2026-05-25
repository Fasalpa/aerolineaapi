package com.aerolinea.aerolineaapi.service;

import com.aerolinea.aerolineaapi.model.Vuelo;
import com.aerolinea.aerolineaapi.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VueloService {

    private final VueloRepository vueloRepository;

    @Autowired
    public VueloService(VueloRepository vueloRepository) {

        this.vueloRepository = vueloRepository;
    }

    public List<Vuelo> findAll() {
        return vueloRepository.findAll();
    }

    public Vuelo save(Vuelo vuelo) {
        return vueloRepository.save(vuelo);
    }

    public Vuelo findById(Long id) {
        return vueloRepository.findById(id).orElse(null);
    }

    public Vuelo update(Long id, Vuelo datosNuevos) {
        Vuelo vueloExistente = findById(id);
        if (vueloExistente == null) {
            return null;
        }

        vueloExistente.setOrigen(datosNuevos.getOrigen());
        vueloExistente.setDestino(datosNuevos.getDestino());
        vueloExistente.setFechaHora(datosNuevos.getFechaHora());
        vueloExistente.setEstado(datosNuevos.getEstado());
        return vueloRepository.save(vueloExistente);
    }

    public boolean delete(Long id) {
        if (vueloRepository.existsById(id)) {
            vueloRepository.deleteById(id);
            return true;
        }
        return false;
    }


}


