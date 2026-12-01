
# Matriz QA — LanReserve

**Responsable de documentación y seguimiento:** Benjamín Méndez

**Proyecto:** LanReserve

## 1. Objetivo

Registrar las pruebas funcionales del sistema LanReserve, documentando los datos de entrada, resultados esperados, resultados reales, evidencias y responsables.

## 2. Matriz de casos de prueba

| ID | Caso de prueba | Datos de entrada | Resultado esperado | Resultado real | Estado | Evidencia | Responsable |
|---|---|---|---|---|---|---|---|
| QA-01 | Inicio de sesión válido | Credenciales válidas de CLIENTE, OPERADOR y ADMIN | Acceso según el rol | Se logró iniciar sesión con los tres roles | Aprobado (acceso) | docs/imagenes/qa-login-cliente.png, qa-login-operador.png, qa-login-admin.png | Benjamín Méndez |
| QA-02 | Inicio de sesión inválido | Usuario existente y contraseña incorrecta | Rechazar acceso | Acceso rechazado; mostró "Credenciales incorrectas. Intenta de nuevo." | Aprobado | docs/imagenes/qa-login-invalido.png | Benjamín Méndez |
| QA-03 | Reserva de máquina | M-01, 01/12/2026, 00:02–01:02 | Registrar reserva | Reserva #1 creada y visible en Mis Reservas, estado PENDIENTE_PAGO | Aprobado | docs/imagenes/qa-reserva-exitosa.png | Benjamín Méndez |
| QA-04 | Reserva con horario ocupado | M-01, 01/12/2026, 00:02–01:02 y 00:07–01:07 | Bloquear reservas superpuestas | Se registraron dos reservas PENDIENTE_PAGO con horarios cruzados | Fallido — severidad alta (#21) | docs/imagenes/qa-reserva-solapada.png | Benjamín Méndez |
| QA-05 | Validación de pago | Reserva #1 en PENDIENTE_PAGO | Cambiar estado a PAGADO | El operador validó el pago y la reserva #1 quedó PAGADO | Aprobado | docs/imagenes/qa-pago-despues.png | Benjamín Méndez |
| QA-06 | Cancelación de reserva | Cliente con reserva #4 en PENDIENTE_PAGO | Permitir cancelar según las reglas del sistema | No se encontró opción de cancelación en Mis Reservas | Bloqueado — funcionalidad no disponible en la interfaz | docs/imagenes/qa-cancelacion-sin-boton.png | Benjamín Méndez |
| QA-07 | Finalización de reserva | Reserva #1 en estado PAGADO | Cambiar estado a COMPLETADA al finalizar la sesión | La consola del operador muestra "Sin acciones"; no hay opción visible para completar la reserva | Bloqueado — función no disponible en la interfaz | docs/imagenes/qa-finalizacion-sin-boton.png | Benjamín Méndez |
| QA-08 | Acceso indebido | CLIENTE intenta acceder a /admin/panel | Denegar acceso | El servidor respondió HTTP 403 Forbidden | Aprobado | docs/imagenes/qa-acceso-denegado.png | Benjamín Méndez |

## 3. Registro de defectos

Los defectos identificados durante las pruebas deberán registrarse mediante GitHub Issues, indicando el caso afectado, los pasos para reproducirlo y las evidencias correspondientes.

QA-04 — Defecto de severidad alta (Issue #21): LanReserve permite crear reservas superpuestas para una misma máquina. Se comprobó en Railway con dos cuentas diferentes, utilizando M-01 el 01/12/2026. Este comportamiento incumple el CU-05 y la regla de disponibilidad establecida.
## 4. Conclusiones de QA

Se ejecutaron 8 casos de prueba funcionales en el despliegue de LanReserve en Railway, obteniendo 5 resultados aprobados, 1 fallido y 2 bloqueados por ausencia de opciones en la interfaz.

El principal defecto identificado corresponde a QA-04, de severidad alta, debido a que el sistema permitió registrar reservas superpuestas para una misma máquina, incumpliendo la regla de negocio documentada en CU-05. Este hallazgo se encuentra relacionado con la issue #21.

Las pruebas QA-06 y QA-07 no pudieron completarse porque no se encontraron opciones visibles para cancelar o finalizar reservas. Se requiere verificar su implementación con el equipo de desarrollo.

Los resultados demuestran el funcionamiento de los accesos, la autenticación, el registro de reservas y la validación de pagos, pero también identifican funcionalidades que necesitan corrección o revisión antes de considerar completo el sistema.
