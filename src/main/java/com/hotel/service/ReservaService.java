package com.hotel.service;

import com.hotel.model.Reserva;
import com.hotel.repository.ReservaRepository;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public String registrarReserva(Reserva reserva) {

        if (tieneCamposVacios(reserva)) {
            return "Debe ingresar los datos requeridos";
        }

        if (!esHabitacionValida(reserva.getNumeroHabitacion())) {
            return "Ingrese una habitación valida";
        }

        if (!esNombreValido(reserva.getNombreCliente())) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!esFechaValida(reserva.getFechaReserva())) {
            return "Debe ingresar una fecha valida";
        }

        repository.guardar(reserva);

        return "El registro ha sido exitoso";
    }


    private boolean tieneCamposVacios(Reserva reserva) {
        return esCampoVacio(reserva.getNumeroHabitacion())
                || esCampoVacio(reserva.getNombreCliente())
                || reserva.getFechaReserva() == null;
    }

    private boolean esCampoVacio(String valor) {
        return valor == null || valor.isBlank();
    }


    private boolean esHabitacionValida(String numeroHabitacion) {
        return numeroHabitacion.matches("[123][0-9]{2}");
    }

    private boolean esNombreValido(String nombreCliente) {
        return nombreCliente.matches("[\\p{L} ]*")
                && nombreCliente.replace(" ", "").length() >= 4;
    }

    private boolean esFechaValida(LocalDate fechaReserva) {
        return fechaReserva.isAfter(LocalDate.now());
    }
}
