package com.hotel.service;

import com.hotel.model.Reserva;
import com.hotel.repository.ReservaRepository;

public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public String registrarReserva(Reserva reserva) {

        if (!reserva.getNumeroHabitacion().matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        return "";
    }
}
