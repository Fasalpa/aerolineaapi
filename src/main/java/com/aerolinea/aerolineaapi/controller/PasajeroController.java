package com.aerolinea.aerolineaapi.controller;


import com.aerolinea.aerolineaapi.model.Pasajero;
import com.aerolinea.aerolineaapi.repository.PasajeroRepository;
import com.aerolinea.aerolineaapi.service.PasajeroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pasajeros")
public class PasajeroController {

    private final PasajeroService pasajeroService;

    @Autowired
    public PasajeroController(PasajeroService pasajeroService) {
        this.pasajeroService = pasajeroService;
    }

    @GetMapping
    public List<Pasajero> obtenerTodosLosPasajeros(){
        return pasajeroService.findAll();
    }
}
