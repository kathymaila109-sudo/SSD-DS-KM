# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar mi reserva **para** liberar el laboratorio si no voy a usarlo.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado un estudiante con una reserva, cuando la cancela con al menos 1 hora de anticipación al inicio (exactamente 1 hora antes sí se puede), entonces la reserva se cancela, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.
- **CA-07 · Cancelación tardía.** Dado un estudiante con una reserva, cuando intenta cancelarla con menos de 1 hora de anticipación, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dada una reserva hecha por un estudiante, cuando otro estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado un número de reserva que no existe, cuando se intenta cancelar, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Modificar el horario de una reserva existente.
