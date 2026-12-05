package com.hotel.service;

import com.hotel.model.Reserva;
import com.hotel.repository.ReservaRepository;

public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public String registrarReserva(Reserva reserva) {

        if (!esHabitacionValida(reserva.getNumeroHabitacion())) {
            return "Ingrese una habitación valida";
        }

        if (!reserva.getNombreCliente().matches("[\\p{L} ]*")
                || reserva.getNombreCliente().replace(" ", "").length() < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        return "";
    }

    private boolean esHabitacionValida(String numeroHabitacion) {
        return numeroHabitacion.matches("[123][0-9]{2}");
    }
}
