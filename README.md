# LanReserve 🖥️

Plataforma web para la reserva de máquinas en centros de cómputo y lan centers.

**Curso:** Herramientas de Desarrollo (100000S61T) — Universidad Tecnológica del Perú (UTP)
**Ciclo:** 2026 – Ciclo 2 (Agosto) · **Carrera:** Ingeniería de Software / Sistemas e Informática
**Etapa actual:** Avance de Proyecto Final 3 (APF3 — Semana 15 · Optimización)

---

## 🎯 Problemática

Los dueños de centros de cómputo y lan centers de gran escala (100+ máquinas) tienen dificultad para vender todas las horas de sus máquinas porque la demanda se gestiona de forma exclusivamente presencial y solo se conoce cuando el cliente llega al local:

- En **horas punta**, pierden al cliente que llega, encuentra el local lleno y se va.
- En **horas valle**, las máquinas permanecen ociosas, consumiendo energía sin retorno.

En ambos casos el resultado es el mismo: **pérdida de ingresos**.

**Solución propuesta:** una plataforma web que permite al cliente consultar la disponibilidad y reservar su máquina con antelación (día y horario), y al negocio adelantar su demanda, organizar mejor su operación y analizar su ocupación.

---

## 🎯 Objetivos

**Objetivo general**

Desarrollar y desplegar una plataforma web que permita la reserva de máquinas en centros de cómputo y lan centers, gestionando la disponibilidad, los pagos y la ocupación del local.

**Objetivos específicos**

1. Implementar los perfiles de Cliente, Administrador y Operador, con sus flujos de reserva, validación de pago y liberación de máquinas.
2. Permitir la consulta de disponibilidad por fecha y horario, evitando la doble reserva mediante la detección de solapamientos.
3. Proveer al administrador un panel de ocupación para la toma de decisiones.
4. Desplegar la plataforma públicamente utilizando Docker y un pipeline de CI/CD.

---

## 👥 Roles

| Rol | Descripción |
|---|---|
| **Cliente** | Consulta disponibilidad, reserva y ve sus reservas; cancelacion planificada |
| **Operador** | Valida pagos simulados y marca no-shows; finalizacion planificada |
| **Administrador** | Consulta el panel de ocupación: máquinas por estado, reservas por estado e ingresos cobrados. La gestión de máquinas y tarifas está planificada |

---

## 🧠 Reglas de negocio clave

1. **La ocupación es sagrada:** una reserva en estado `PAGADO` no puede ser pisada por nadie.
2. **Extender = nueva reserva:** la estadía se extiende creando una reserva para el bloque siguiente (si está libre), nunca alargando la actual.
3. **Reubicación:** si no se puede extender en la misma máquina, se busca otra libre; si no hay ninguna, el cliente termina su hora.
4. **Cancelación libre hasta 2 horas antes** del inicio; después, solo el operador.
5. **No-show:** tras 15 minutos de gracia sin asistencia, el operador marca la reserva como `VENCIDA` y la máquina queda libre.
6. **Disponibilidad derivada:** una máquina está libre si no está en mantenimiento y no tiene reservas activas (`PENDIENTE_PAGO` / `PAGADO`) que se solapen en ese horario.

**Ciclo de vida de una reserva:**

```
PENDIENTE_PAGO ──(operador valida pago)──▶ PAGADO ──(operador libera)──▶ COMPLETADA
      │                                        │
      ├─(cliente cancela ≤2h antes)──▶ CANCELADA
      └─(no llega / no-show)──────────▶ VENCIDA
```

**Delimitación del alcance (por decisión de diseño):**

- Pago simulado (validación en el local), sin integración con pasarelas de pago.
- Disponibilidad consultada por fecha y horario, sin estado de máquinas en tiempo real.
- Un solo local por instancia (sin multi-sede) y sin aplicación móvil.
- Reserva presencial en mostrador: el operador registra al cliente (nombre + celular) y la reserva nace en `PAGADO` (`canal = PRESENCIAL`); la reserva web nace en `PENDIENTE_PAGO` (`canal = WEB`). Un mismo sistema, dos canales.

---
## ⚙️ Funcionalidades

### Implementadas
- Registro y autenticación por roles (CLIENTE, OPERADOR, ADMIN)
- Consulta de disponibilidad por fecha y horario (bloques de 1 hora)
- Reserva web con ciclo de estado (PENDIENTE_PAGO, PAGADO, VENCIDA)
- Validación de pago simulado y marcado de inasistencia por el operador
- Panel de ocupación categorizado (ocupación, demanda, ingresos, operativa), de solo lectura
- Registro de cliente presencial por el operador (reserva presencial completa pendiente)

### Planificadas
- CRUD de máquinas y tarifas desde el panel de administración
- Cancelación y finalización de reservas por parte del cliente
- Gestión de usuarios y cambio de contraseña
- Activación de cuenta con código de un solo uso

---

## 🛠️ Stack tecnológico

| Capa | Tecnología |
|---|---|
| Control de versiones | Git + GitHub |
| Backend | Spring Boot 4 (Java 21) |
| Frontend | Thymeleaf (server-side, una sola app) |
| Base de datos | MySQL 8 |
| Contenedores | Docker + Docker Compose (configurado) |
| CI/CD | GitHub Actions (CI y job CD; evidencia en la release) |
| Despliegue | Railway (demo publica; CD mediante GitHub Actions) |

---

## 📁 Estructura del repositorio

```
Proyecto-HD/
├── lancenterhd/       # Aplicación Spring Boot (backend + vistas Thymeleaf)
│   ├── src/main/java/com/lancenter/lancenterhd/
│   ├── src/main/resources/
│   ├── src/test/
│   ├── mvnw / mvnw.cmd
│   └── pom.xml
├── docs/               # Documentación del proyecto (en construcción)
├── CONTRIBUTING.md
└── README.md
```

---

## 🚀 Cómo ejecutar

### Requisitos

- JDK 21
- Maven 3.9+ (se incluye el wrapper `mvnw`)
- MySQL 8 en `localhost:3306` (base de datos `lancenterhd`)

### Ejecutar la aplicación

```bash
cd lancenterhd
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

En Windows, usar `.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"`.

- Aplicación: http://localhost:8080

### Ejecutar las pruebas

```bash
cd lancenterhd
./mvnw test
```

En Windows, usar `.\mvnw.cmd test`.

---

## 🌿 Estrategia de ramificación (Git Flow)

- `main` — versión estable (protegida, solo se integra vía Pull Request).
- `develop` — rama de integración del equipo.
- `feature/<nombre>` — una rama por funcionalidad.
- `release/vX.Y.Z` — preparación de entrega por avance.

**Reglas de colaboración (ver `CONTRIBUTING.md`):**

- Cada funcionalidad se desarrolla en su rama `feature/` y se fusiona a `develop` vía Pull Request, con revisión de al menos un compañero.
- Los commits usan mensajes semánticos: `feat:`, `fix:`, `docs:`, `refactor:`.
- Los conflictos de merge se resuelven documentando la decisión en el PR.
- Cada avance se etiqueta con un tag/release (`v0.1.0` para el APF1 y `v0.2.0` para el APF2).

---

## 🗺️ Roadmap (alineado al curso)

| Fase | Hito | Semana |
|---|---|---|
| Repo Git/GitHub, branching, PRs | **APF1** | 6 |
| Colaboración + issues + CI | **APF2** | 11 |
| Optimización, documentación y poda de ramas | **APF3** | 15 |
| Docker + cloud + demo final | **PROY** | 18 |

---

## 👤 Equipo

| Integrante | Código | GitHub | Módulo |
|---|---|---|---|
| Torres Ayala, Samuel Jeremy | U23259582 | [Samuel7-A](https://github.com/Samuel7-A) | BD / DevOps — modelo de datos, Docker, CI/CD, despliegue |
| Orellana Astovilca, Jose Fernando | U23268433 | [KennySor](https://github.com/KennySor) | Backend 2 — reservas, módulo Operador, lógica del panel |
| Evangelista Beldy Keny Andre | U23230437 | [Kaiilo1020](https://github.com/Kaiilo1020) | Backend 1 — autenticación, usuarios, módulo Administrador |
| Quiroz Leon, Sebastian Mathias | U23226705 | [limbar13](https://github.com/limbar13) | Frontend 1 — vistas de Cliente (búsqueda, reserva, historial) |
| Villacorta Latorre, Christian Aldair | U23241195 | [Christian-Aldair-Villacorta-Latorre](https://github.com/Christian-Aldair-Villacorta-Latorre) | Frontend 2 — vistas de Administrador y Operador |
| Mendez Morales, Benjamin | U22240797 | [benjamin46-hue](https://github.com/benjamin46-hue) | Documentación / QA — diagramas, casos de uso, pruebas |

> Asignación propuesta y rotativa: todos entienden el sistema completo y revisan los Pull Requests de los demás, aunque cada uno sea dueño de un módulo.

---

## 📌 Estado del proyecto

- [x] Definición de problemática, objetivos, roles y reglas de negocio
- [x] Esqueleto Spring Boot + Thymeleaf compilando
- [x] Modelo de datos (3 entidades: Usuario, Maquina, Reserva) y doble canal (WEB/PRESENCIAL)
- [x] Autenticación de clientes y Administrador
- [x] Módulo Operador (validar pago, liberar máquina y marcar no-show)
- [x] Vistas Thymeleaf de Cliente, Operador y Administrador
- [x] Docker y Compose operativo
- [x] CI activo en cada push (GitHub Actions, build con pruebas)
- [x] APF2 — tag `v0.2.0` publicado
- [x] APF3 — refactorización, documentación y poda de ramas
- [x] Pipeline CD configurado; evidencia de ejecucion en las notas de release.
- [ ] CRUD de máquinas y tarifas


## Despliegue final y alcance verificado

Demo: https://lanreserve-production.up.railway.app. Consultar [la guia de despliegue y validacion](docs/despliegue-produccion.md). Las reglas de negocio y objetivos describen el alcance propuesto; no todas estan implementadas. La demo no debe utilizar datos reales.


## Alcance de la entrega final

- 67 pruebas automatizadas aprobadas en develop (PR #55 incluido).
- CI implementado con GitHub Actions.
- Despliegue publico manual en Railway verificado.
- CD configurado mediante GitHub Actions: deploy solo en push a main y despues del CI. Evidencia de ejecucion en las notas de release.
- Issue #11: activacion por codigo planificada hasta
  incorporar los controles de seguridad necesarios.
- Issue #21: correccion de solapamientos integrada en PR #55; la issue abarca otras funciones pendientes.
- La plataforma constituye una demostracion academica.
