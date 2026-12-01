
# Matriz QA — LanReserve

**Responsable de documentación y seguimiento:** Benjamín Méndez

**Proyecto:** LanReserve

## 1. Objetivo

Registrar las pruebas funcionales del sistema LanReserve, documentando los datos de entrada, resultados esperados, resultados reales, evidencias y responsables.

## 2. Matriz de casos de prueba

| ID | Caso de prueba | Datos de entrada | Resultado esperado | Resultado real | Estado | Evidencia | Responsable |
|---|---|---|---|---|---|---|---|
| QA-01 | Inicio de sesión válido | Credenciales válidas de CLIENTE, OPERADOR y ADMIN | Acceso según el rol | Se logró iniciar sesión con los tres roles | Aprobado (acceso) | Capturas pendientes | Benjamín Méndez |
| QA-02 | Inicio de sesión inválido | Usuario existente y contraseña incorrecta | Rechazar acceso | Acceso rechazado; mostró "Credenciales incorrectas. Intenta de nuevo." | Aprobado | docs/imagenes/qa-login-invalido.png | Benjamín Méndez |
| QA-03 | Reserva de máquina | M-01, 01/12/2026, 00:02–01:02 | Registrar reserva | Reserva #1 creada y visible en Mis Reservas, estado PENDIENTE_PAGO | Aprobado | docs/imagenes/qa-reserva-exitosa.png | Benjamín Méndez |
| QA-04 | Reserva con horario ocupado | M-01, 01/12/2026, 00:02–01:02 y 00:07–01:07 | Bloquear reservas superpuestas, incluso en estado PENDIENTE_PAGO | Se crearon dos reservas superpuestas en Railway | Fallido — severidad alta (#21) | docs/imagenes/qa-reserva-solapada.png | Benjamín Méndez |
| QA-05 | Validación de pago | Reserva pendiente | Actualizar estado a PAGADO | Pendiente de ejecutar | No ejecutado | Pendiente | Por asignar |
| QA-06 | Cancelación de reserva | Reserva dentro del plazo permitido | Cambiar estado a CANCELADA | Pendiente de ejecutar | No ejecutado | Pendiente | Por asignar |
| QA-07 | Finalización de reserva | Reserva pagada que terminó su sesión | Cambiar estado a COMPLETADA | Pendiente de ejecutar | No ejecutado | Pendiente | Por asignar |
| QA-08 | Acceso indebido | CLIENTE intenta acceder a /admin/panel | Denegar acceso | El servidor respondió HTTP 403 Forbidden | Aprobado | docs/imagenes/qa-acceso-denegado.png | Benjamín Méndez |

## 3. Registro de defectos

Los defectos identificados durante las pruebas deberán registrarse mediante GitHub Issues, indicando el caso afectado, los pasos para reproducirlo y las evidencias correspondientes.

## 4. Conclusiones de QA

Pendiente de completar cuando se ejecuten las pruebas y se registren los resultados reales.
