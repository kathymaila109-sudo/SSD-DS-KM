# Plan técnico · HU-02

## Decisiones

- En `ServicioReservas` se agrega el método `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`.
- La hora actual se recibe como parámetro (`ahora`).
- Al cancelar, la reserva se elimina de la lista en memoria, así el laboratorio queda libre y deja de contar para el límite.
- Reserva inexistente (CA-09) lanza `IllegalArgumentException`.
- Cancelación tardía (CA-07) y reserva de otra persona (CA-08) lanzan `IllegalStateException`.

## Pruebas

- Archivo `src/test/java/reservas/CancelarTest.java`, al menos una prueba por criterio, de CA-06 a CA-09.
