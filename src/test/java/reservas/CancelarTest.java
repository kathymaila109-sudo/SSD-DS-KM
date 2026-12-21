package reservas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;
import org.junit.Test;

public class CancelarTest {

    private final ServicioReservas servicio = new ServicioReservas();
    private final LocalDateTime inicio = LocalDateTime.of(2026, 12, 24, 10, 0);

    @Test
    public void cancelarExactamenteUnaHoraAntesLiberaLaboratorioYLimite() {
        // Verifica: CA-06
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);
        servicio.reservar("ana", "LAB-2", inicio, 1);

        servicio.cancelar(reserva.getId(), "ana", inicio.minusHours(1));

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicio, inicio.plusHours(1)));
        assertEquals(1, servicio.reservasDe("ana").size());
        servicio.reservar("ana", "LAB-3", inicio, 1);
        assertEquals(2, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelarConMenosDeUnaHoraSeRechaza() {
        // Verifica: CA-07
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);

        IllegalStateException error = assertThrows(IllegalStateException.class,
                () -> servicio.cancelar(reserva.getId(), "ana", inicio.minusMinutes(59)));

        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación",
                error.getMessage());
    }

    @Test
    public void cancelarReservaDeOtroEstudianteSeRechaza() {
        // Verifica: CA-08
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);

        IllegalStateException error = assertThrows(IllegalStateException.class,
                () -> servicio.cancelar(reserva.getId(), "luis", inicio.minusHours(2)));

        assertEquals("Solo quien hizo la reserva puede cancelarla", error.getMessage());
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(999, "ana", inicio.minusHours(2)));

        assertEquals("La reserva no existe", error.getMessage());
    }
}
