package com.hotel.service;
import com.hotel.model.Reserva;
import com.hotel.repository.ReservaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.verify;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
public class ReservaServiceTest {
    @Mock
    private ReservaRepository repository;

    @InjectMocks
    private ReservaService service;

    @Test
    void RES001_numeroHabitacionInvalido() {

        Reserva reserva = new Reserva(
                "401",
                "Carlos",
                LocalDate.now().plusDays(1)
        );

        String resultado = service.registrarReserva(reserva);

        assertEquals("Ingrese una habitación valida", resultado);
        verifyNoInteractions(repository);
    }

    @Test
    void RES002_nombreClienteInvalido() {

        Reserva reserva = new Reserva(
                "101",
                "Ana",
                LocalDate.now().plusDays(1)
        );

        String resultado = service.registrarReserva(reserva);

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                resultado
        );

        verifyNoInteractions(repository);
    }

    @Test
    void RES003_fechaReservaInvalida() {

        Reserva reserva = new Reserva(
                "101",
                "Carlos",
                LocalDate.now().minusDays(1)
        );

        String resultado = service.registrarReserva(reserva);

        assertEquals(
                "Debe ingresar una fecha valida",
                resultado
        );

        verifyNoInteractions(repository);
    }

    @Test
    void RES004_camposObligatoriosVacios() {

        Reserva reserva = new Reserva(
                "",
                "Carlos",
                LocalDate.now().plusDays(1)
        );

        String resultado = service.registrarReserva(reserva);

        assertEquals(
                "Debe ingresar los datos requeridos",
                resultado
        );

        verifyNoInteractions(repository);
    }

    @Test
    void RES005_registroExitoso() {

        Reserva reserva = new Reserva(
                "201",
                "Carlos",
                LocalDate.now().plusDays(1)
        );

        String resultado = service.registrarReserva(reserva);

        assertEquals(
                "El registro ha sido exitoso",
                resultado
        );

        verify(repository).guardar(reserva);
    }

}
