
# Informe Final — LanReserve

**Proyecto:** Plataforma de reserva de máquinas para centros de cómputo y lan centers
**Curso:** Herramienta de Desarrollo
**Universidad:** Universidad Tecnológica del Perú (UTP)
**Periodo:** 2026-II

## 1. Objetivo del trabajo colaborativo

El proyecto **LanReserve** tiene como objetivo desarrollar una plataforma web que permita gestionar la disponibilidad y reserva de máquinas en centros de cómputo y lan centers, facilitando la atención de clientes y la administración de los equipos.

Para su desarrollo, se organizó un equipo de seis integrantes con responsabilidades distribuidas entre backend, frontend, base de datos, DevOps y documentación/QA.

El trabajo colaborativo se desarrolló mediante **Git y GitHub**, utilizando ramas independientes, commits, Pull Requests, revisiones de código y herramientas de integración continua.

Durante las fases APF1, APF2, APF3 y Proyecto Final, el equipo aplicó prácticas de colaboración para:

- Distribuir responsabilidades y desarrollar funcionalidades en paralelo.
- Integrar cambios de manera controlada mediante Pull Requests.
- Identificar y resolver conflictos de integración.
- Ejecutar pruebas automatizadas con GitHub Actions.
- Refactorizar componentes para mejorar la mantenibilidad.
- Mantener organizado el repositorio mediante la poda de ramas.
- Documentar los avances y conservar evidencias verificables.

**Objetivo del trabajo colaborativo:** demostrar la aplicación de herramientas y buenas prácticas de desarrollo colaborativo, garantizando la trazabilidad de las contribuciones y una integración ordenada del proyecto.

## 2. Desarrollo del proyecto por fases

### 2.1. APF1

Durante el **Avance de Proyecto Final 1 (APF1)**, el equipo estableció las bases del desarrollo colaborativo de LanReserve.

Se definió la problemática de los centros de cómputo y lan centers, donde los clientes no siempre pueden conocer anticipadamente la disponibilidad de máquinas.

Como solución, se planteó una plataforma web que permitiera consultar la disponibilidad de equipos, registrar reservas y administrar las operaciones del establecimiento.

**Actividades principales:**

- Definición de la problemática y los objetivos del proyecto.
- Identificación de los perfiles Cliente, Operador y Administrador.
- Distribución de responsabilidades entre los seis integrantes.
- Selección de las herramientas de desarrollo y colaboración.
- Organización inicial del repositorio GitHub.
- Planificación de funcionalidades y entregables.

**Herramientas consideradas:**
Git, GitHub, Java, Spring Boot, MySQL, Docker y herramientas de comunicación del equipo.

**Resultado:** Se establecieron el alcance inicial, las responsabilidades y la planificación necesaria para comenzar el desarrollo colaborativo de LanReserve.

### 2.2. APF2

Durante el **Avance de Proyecto Final 2 (APF2)**, el equipo de LanReserve fortaleció el desarrollo colaborativo mediante el uso de Git, GitHub, ramas de trabajo y Pull Requests.

El objetivo de esta etapa fue demostrar cómo los integrantes desarrollaron funcionalidades de manera paralela, integraron sus cambios y resolvieron conflictos de código.

**Actividades principales:**

- Creación de ramas independientes para desarrollar funcionalidades.
- Registro de cambios mediante commits.
- Creación y revisión de Pull Requests hacia `develop`.
- Integración de funcionalidades del backend y frontend.
- Identificación y resolución de conflictos de integración.
- Ejecución de pruebas automatizadas mediante GitHub Actions.
- Documentación de los procedimientos y evidencias de GitHub.

**Resolución de conflictos:**

Durante la integración se registraron conflictos entre ramas. El equipo documentó las diferencias encontradas y las acciones realizadas para resolverlas, conservando evidencias del proceso.

Las capturas incluyen conflictos de integración, modificaciones en archivos y verificaciones posteriores.

**Evidencias disponibles:**

- `docs/informe-apf2.md`: documentación del segundo avance.
- `docs/imagenes/conflicto1.png`
- `docs/imagenes/conflicto2.png`
- `docs/imagenes/conflicto3.png`
- `docs/imagenes/readme-resuelto.png`
- `docs/imagenes/pr-informe-apf2.png`

**Resultado:** El APF2 permitió fortalecer el flujo de colaboración del equipo, documentar conflictos reales y demostrar la integración controlada de cambios mediante GitHub.

### 2.3. APF3

Durante el **Avance de Proyecto Final 3 (APF3)**, el equipo se enfocó en optimizar la estructura del repositorio LanReserve, refactorizar componentes del sistema y mejorar las prácticas de integración continua.

**Actividades principales:**

- Inventario inicial de 28 ramas remotas.
- Evaluación de ramas integradas y Pull Requests pendientes.
- Eliminación segura de 25 ramas: 23 manualmente y 2 automáticamente.
- Reducción del número de ramas de 28 a 3 (89,29 %) al finalizar la poda.
- Verificación de conservación de commits mediante `git merge-base --is-ancestor`.
- Refactorización de estilos CSS — PR #32.
- Integración de seguridad por roles y navbar compartido — PR #34.
- Optimización del pipeline CI y generación del JAR — PR #36.
- Separación de lógica de negocio en `OperadorService` — PR #38.
- Refactorización del navbar según roles — PR #39.
- Organización de actividades mediante GitHub Projects y tablero Kanban.

**Aclaración del estado de las ramas:**

Las tres ramas conservadas (`main`, `develop` y `docs/informe-apf2`) corresponden al resultado histórico de la poda del 17/11/2026. Posteriormente, el PR #23 fue fusionado y su rama se eliminó.

**Documentación y evidencias:**

El procedimiento, los resultados y las capturas se registraron en `docs/informe-apf3.md`, mediante el PR #42.

**Resultado:** El APF3 permitió mejorar la organización del repositorio, fortalecer la mantenibilidad del sistema y documentar las buenas prácticas de trabajo colaborativo.

### 2.4. Proyecto Final

En la fase de **Proyecto Final (PROY)**, el equipo de LanReserve se enfocó en integrar las mejoras desarrolladas, corregir defectos y preparar el sistema para su evaluación y sustentación.

**Actividades realizadas:**

- Integración de mejoras de los módulos de cliente, operador y administrador.
- Corrección de formularios y presentación de las interfaces.
- Incorporación de pruebas adicionales para el controlador de reservas.
- Revisión de la configuración de los entornos de desarrollo.
- Consolidación de la documentación técnica.
- Preparación de evidencias para el informe y la exposición final.

**Pull Requests relevantes:**

- **PR #43:** integración posterior al APF3, registrada en el historial del repositorio.
- **PR #44:** mejoras del módulo de cliente e incorporación de dos pruebas en `ReservaControllerTest`.
- **PR #45:** reconciliación de cambios.
- **PR #46:** ajustes del perfil de desarrollo.
- **PR #47:** documentación del procedimiento de poda.

**Estado de las pruebas:**

Tras la integración del PR #44, se reportaron **43 pruebas exitosas y 0 fallos** en el proceso de integración continua.

Este resultado corresponde a las pruebas automatizadas y no demuestra, por sí solo, que todos los flujos funcionales estén completos.

**Aspectos pendientes de verificación:**

- Flujo completo de reserva, pago y finalización.
- Cancelación de reservas.
- Restricciones de acceso según los roles.
- Comportamiento de los módulos de operador y administrador.

**Resultado:** Esta fase concentra la integración final del sistema, la revisión de funcionalidades, las pruebas y la preparación de los entregables académicos. Su cierre dependerá de los resultados de las verificaciones pendientes.

## 3. Organización del equipo y contribuciones

El equipo de LanReserve estuvo conformado por seis integrantes, quienes asumieron responsabilidades específicas en el desarrollo del sistema.

La participación se organizó por áreas técnicas, utilizando GitHub para registrar los cambios mediante ramas, commits, Pull Requests y revisiones.

### 3.1. Distribución de responsabilidades

| Integrante | Rol | Contribuciones documentadas | Evidencia |
|---|---|---|---|
| Samuel Torres Ayala | BD / DevOps | Integración de seguridad, configuración de CI y generación del JAR | PR #34, #36 |
| José Fernando Orellana | Backend 2 | Desarrollo de entidades y funcionalidades relacionadas con reservas | Historial de commits y PR del backend |
| Keny Evangelista | Backend 1 | Refactorización de servicios, poda de ramas y verificaciones del repositorio | PR #38, informe APF3 |
| Sebastián Quiroz | Frontend 1 | Mejoras visuales, estilos CSS y vistas del cliente | PR #32 |
| Christian Villacorta | Frontend 2 | Consola de operador y navbar adaptado según roles | PR #39 |
| Benjamín Méndez | Documentación / QA | Informes APF2/APF3, evidencias, Kanban y documentación final | PR #23, #42 |

### 3.2. Trazabilidad de contribuciones

Las contribuciones se documentaron mediante ramas de trabajo, commits y Pull Requests hacia `develop`.

Cada Pull Request permite identificar el autor, los archivos modificados, las revisiones recibidas y las verificaciones de integración continua.

Para evaluar la participación se consideran tanto los cambios técnicos como la documentación, las pruebas y la revisión colaborativa.

**Nota:** La cantidad de Pull Requests no representa por sí sola el esfuerzo ni la complejidad de las tareas realizadas.

### 3.3. Gestión de actividades mediante GitHub Projects (Kanban)

Durante el APF3 de LanReserve, se utilizó **GitHub Projects** como herramienta para gestionar y visualizar las actividades mediante un tablero Kanban.

El tablero fue creado para organizar las tareas de optimización, refactorización y documentación del proyecto, sin necesidad de utilizar plataformas externas como Jira o Trello.

Se establecieron tres columnas:

- **Todo:** tareas pendientes de realizar.
- **In Progress:** tareas que se encuentran en desarrollo.
- **Done:** tareas finalizadas.

Se vincularon los siguientes issues del repositorio:

| Issue | Actividad | Estado registrado |
|---|---|---|
| #31 | Refactorización de estilos CSS | Done |
| #33 | Refactorización del navbar | Done |
| #35 | Mejoras de infraestructura y CI | Done |
| #37 | Refactorización del backend | Done |
| #41 | Documentación del informe APF3 | In Progress |

El tablero permitió relacionar las tareas con los issues de GitHub y mantener un seguimiento visual de las actividades realizadas.

**Evidencia del tablero Kanban del APF3:**

![Tablero Kanban del APF3](imagenes/apf3-kanban.png)

**Resultado:** GitHub Projects permitió organizar el trabajo colaborativo y documentar el avance de las tareas dentro del mismo entorno donde se gestionaron el código y los Pull Requests.

## 4. Estrategia de ramas y Git Flow

Para desarrollar LanReserve de manera colaborativa, el equipo utilizó una estrategia de ramas basada en Git Flow, adaptada a las necesidades del proyecto.

### 4.1. Organización de ramas

| Tipo de rama | Función |
|---|---|
| `main` | Mantener la versión principal del proyecto. |
| `develop` | Integrar los cambios aprobados durante el desarrollo. |
| `feature/*` | Desarrollar nuevas funcionalidades. |
| `fix/*` | Corregir errores detectados. |
| `refactor/*` | Mejorar la estructura del código sin cambiar su comportamiento esperado. |
| `docs/*` | Elaborar y actualizar la documentación. |
| `release/*` | Preparar versiones para su integración final. |
| `infra/*` | Realizar cambios de infraestructura y automatización. |

### 4.2. Flujo de trabajo colaborativo

El proceso utilizado por el equipo consistió en:

1. Crear una rama de trabajo a partir de `develop`.
2. Desarrollar una funcionalidad, corrección o documento.
3. Registrar los cambios mediante commits.
4. Subir la rama al repositorio remoto.
5. Crear un Pull Request hacia `develop`.
6. Solicitar la revisión de otro integrante.
7. Ejecutar las verificaciones automatizadas de GitHub Actions.
8. Fusionar el Pull Request después de cumplir las condiciones requeridas.

Este procedimiento permitió integrar cambios de manera controlada y conservar un historial de las contribuciones realizadas.

### 4.3. Protección de ramas y controles de integración

Durante la revisión del repositorio se verificó que `main` y `develop` no tenían reglas de protección de ramas configuradas que exigieran revisiones aprobatorias obligatorias. Tampoco se encontraron rulesets activos.

Sin embargo, se identificó el check `build` como requisito de integración en `develop`, así como la eliminación automática de ramas después de fusionar los Pull Requests.

Se recomienda configurar formalmente la protección de `main` y `develop`, incluyendo revisiones aprobatorias obligatorias y verificaciones de CI, para fortalecer la seguridad y el control del trabajo colaborativo.

### 4.4. Aplicación en LanReserve

Un ejemplo de este flujo es el PR #42, correspondiente al informe APF3, desarrollado en la rama `docs/informe-apf3` y dirigido a `develop`.

El informe pasó por observaciones de revisión, correcciones documentadas en commits y verificaciones del pipeline CI.

Esta experiencia evidencia que Git Flow no consiste únicamente en crear ramas, sino también en revisar, corregir, verificar e integrar los aportes del equipo.

## 5. Poda y mantenimiento del repositorio

Durante el APF3, el equipo realizó una poda de ramas para mantener organizado el repositorio LanReserve y eliminar referencias que ya no eran necesarias.

### 5.1. Estado inicial y resultados

Antes de la poda, el repositorio contaba con 28 ramas remotas acumuladas durante el desarrollo.

| Indicador | Resultado |
|---|---:|
| Ramas iniciales | 28 |
| Eliminadas manualmente | 23 |
| Eliminadas automáticamente | 2 |
| Total eliminadas | 25 |
| Ramas conservadas al finalizar la poda | 3 |
| Reducción | 89,29 % |

Las tres ramas conservadas al finalizar la operación del 17/11/2026 fueron:

- `main`
- `develop`
- `docs/informe-apf2`

Esta última se conservó porque el PR #23 estaba pendiente en ese momento. Posteriormente, el 18/11/2026, fue fusionado y su rama eliminada.

### 5.2. Procedimiento seguro de eliminación

La poda fue realizada por Keny Evangelista, previa revisión de las ramas y sus Pull Requests asociados.

Se utilizaron comandos de Git para sincronizar referencias y comprobar que los commits estuvieran integrados:

```bash
git fetch --prune origin
git merge-base --is-ancestor origin/<rama> origin/develop
git merge-base --is-ancestor origin/<rama> origin/main
```

Para eliminar una rama remota validada se utilizó:

```bash
git push origin --delete nombre-rama
```

Los criterios de seguridad fueron:

- No eliminar ramas con Pull Requests abiertos.
- Verificar que sus commits ya estuvieran integrados en `develop` o `main`.
- Conservar las ramas principales.
- Revisar el resultado después de cada eliminación.

### 5.3. Verificaciones posteriores

Se verificó que el commit inicial `852dcc1f`, anteriormente referenciado por `Rama-Secundaria`, continuara presente en las ramas principales.

Se utilizó el comando:

```bash
git branch -r --contains 852dcc1f
```

Las verificaciones documentadas no identificaron pérdida de commits ni Pull Requests afectados por la poda.

### 5.4. Evidencias

Las capturas del procedimiento y sus resultados se encuentran en el informe APF3:

- `docs/informe-apf3.md`
- `docs/imagenes/apf3-prune.jfif`
- `docs/imagenes/apf3-ramas-actuales.png`
- `docs/imagenes/apf3-verificacion-commit.png`

**Evidencia 1. Limpieza de referencias remotas:**

![Limpieza de ramas mediante git fetch --prune](imagenes/apf3-prune.jfif)

**Evidencia 2. Estado histórico de las ramas:**

![Ramas registradas después de la poda](imagenes/apf3-ramas-actuales.png)

**Evidencia 3. Verificación de conservación de commits:**

![Verificación del commit 852dcc1f](imagenes/apf3-verificacion-commit.png)

Estas evidencias corresponden al momento en que se ejecutó y documentó la poda; no representan necesariamente el estado actual de las ramas.

**Resultado:** La eliminación controlada de ramas permitió reducir el repositorio en un 89,29 % y mantener las referencias necesarias para continuar el desarrollo.

## 6. Commits, Pull Requests y resolución de conflictos

En LanReserve se utilizó GitHub para registrar los cambios, revisar las contribuciones y controlar la integración del trabajo de los seis integrantes.

### 6.1. Registro de commits

Cada integrante realizó commits para guardar los cambios desarrollados en su rama de trabajo.

Los commits permitieron mantener un historial de modificaciones, identificar responsables y recuperar versiones anteriores cuando fue necesario.

Como ejemplo, durante la elaboración del informe APF3 se registraron los siguientes commits:

| Commit | Descripción |
|---|---|
| `e805a15` | Estructura inicial del informe APF3 |
| `0ab0a85` | Criterios y resultados de poda |
| `3732510` | Evidencias y tablero Kanban |
| `156766a` | Correcciones de observaciones del informe |

### 6.2. Pull Requests y revisiones

Los Pull Requests permitieron solicitar la integración de cambios a `develop`, revisar archivos modificados y ejecutar verificaciones automáticas.

Entre las contribuciones documentadas se encuentran:

| PR | Contribución |
|---|---|
| #23 | Informe APF2 |
| #32 | Refactorización de CSS |
| #34 | Seguridad por roles y navbar compartido |
| #36 | Optimización del pipeline CI |
| #38 | Refactorización de servicios backend |
| #39 | Navbar adaptado según roles |
| #42 | Informe APF3 y correcciones de revisión |
| #44 | Mejoras del módulo cliente y pruebas adicionales |
| #50 | Implementación de protección CSRF y actualización de pruebas de autenticación |
| #51 | Configuración de producción e incorporación de pruebas de DatosProduccionTest |

El PR #42 constituye un ejemplo del proceso de revisión: el informe recibió observaciones sobre el estado histórico del PR #23 y el número de pruebas automatizadas. Estas observaciones se atendieron mediante el commit `156766a`.

### 6.3. Resolución de conflictos

Durante el APF2 se documentaron conflictos reales de integración entre ramas de trabajo.

El equipo revisó los archivos involucrados, comparó los cambios de las ramas y resolvió las diferencias antes de continuar con la integración.

Las evidencias disponibles incluyen:

- Conflictos de contenido y estado.
- Conflictos relacionados con archivos de configuración y documentación.
- Capturas de la resolución y verificaciones posteriores.

**Evidencias:**

![Conflicto documentado durante APF2](imagenes/conflicto1.png)

![Resolución de conflicto](imagenes/resolucion1.png)

![Archivo README después de la resolución](imagenes/readme-resuelto.png)

Las capturas corresponden a situaciones documentadas en el segundo avance. El detalle de los archivos y decisiones tomadas se conserva en `docs/informe-apf2.md`.

### 6.4. Resultado del trabajo colaborativo

El uso de commits, Pull Requests, revisiones y resolución de conflictos permitió integrar contribuciones de manera controlada.

Además, las observaciones realizadas por otros integrantes demostraron la importancia de revisar tanto el código como la documentación antes de incorporarlos a `develop`.

## 7. Pruebas, integración continua y despliegue

Durante el desarrollo de LanReserve, el equipo utilizó pruebas automatizadas y GitHub Actions para verificar los cambios integrados al repositorio.

### 7.1. Pruebas automatizadas

El proyecto utiliza Java, Spring Boot, Maven y pruebas automatizadas para validar el comportamiento de diferentes componentes.

Entre las pruebas documentadas se encuentran:

- `SeguridadWebTest`: verificación de aspectos de seguridad web.
- `AuthFlujoTest`: pruebas relacionadas con la autenticación.
- `NavbarVisibilidadTest`: validación de la visibilidad del navbar.
- Pruebas de `OperadorService`: validación de lógica de negocio.
- `ReservaControllerTest`: pruebas del controlador de reservas.

**Evolución de las pruebas:**

| Evidencia | Resultado registrado |
|---|---|
| PR #32 | 20 pruebas aprobadas |
| PR #38 | 41 pruebas, 0 fallos |
| PR #39 | 33 pruebas aprobadas en su ejecución |
| PR #44 | 43 pruebas, 0 fallos |
| CI de develop tras PR #50 y #51 | 51 pruebas, 0 fallos, 0 errores y 0 omitidas |

Las cifras corresponden a diferentes ejecuciones del proyecto y no deben sumarse.

Tras la integración de los PR #50 y #51, el proyecto alcanzó 51 pruebas automatizadas, con 0 fallos, 0 errores y 0 pruebas omitidas, según la ejecución de GitHub Actions 46582751580.


### 7.2. Integración continua con GitHub Actions

LanReserve utiliza GitHub Actions para comprobar automáticamente la compilación y las pruebas durante la integración de cambios.

En el PR #36 se documentaron mejoras del pipeline, incluyendo:

- Ampliación de los disparadores a ramas `release/*` y `fix/*`.
- Ejecución de `mvn package`.
- Compilación y ejecución de las pruebas.
- Generación del archivo JAR.
- Publicación del artefacto mediante `actions/upload-artifact@v4`.

Este proceso permite detectar errores antes de integrar los cambios.

**Evidencia:** ejecuciones del workflow `build` en GitHub Actions y comprobaciones asociadas a los Pull Requests.

### 7.3. Generación de artefactos y despliegue

Durante el desarrollo de LanReserve se implementaron procesos de integración continua, generación de artefactos y despliegue de la aplicación.

| Actividad | Significado | Evidencia documentada |
|---|---|---|
| Integración continua (CI) | Compilación y ejecución de pruebas automatizadas | GitHub Actions |
| Generación de artefactos | Empaquetado de la aplicación en un archivo JAR | PR #36 |
| Despliegue | Ejecución de la aplicación en un servidor accesible públicamente | Railway |

La aplicación fue desplegada en Railway y se verificó su acceso mediante el navegador web.

**URL del despliegue:** https://lanreserve-production.up.railway.app

Durante las pruebas funcionales realizadas en el entorno desplegado se comprobó el inicio de sesión con los roles CLIENTE, OPERADOR y ADMIN, el registro de reservas y las restricciones de acceso según el rol.

No obstante, se identificó un defecto funcional relacionado con las reservas superpuestas, documentado en QA-04 y vinculado a la issue #21. Por tanto, el despliegue accesible no implica que todas las funcionalidades estén libres de defectos.

### 7.4. Pruebas funcionales y aseguramiento de calidad

Se documentaron ocho casos de prueba funcionales en el despliegue de LanReserve en Railway, con los siguientes resultados:

| Caso | Prueba | Resultado |
|---|---|---|
| QA-01 | Inicio de sesión con CLIENTE, OPERADOR y ADMIN | Aprobado |
| QA-02 | Rechazo de credenciales incorrectas | Aprobado |
| QA-03 | Registro de reserva disponible | Aprobado |
| QA-04 | Prevención de reservas superpuestas | Fallido — severidad alta (#21) |
| QA-05 | Validación de pago por OPERADOR | Aprobado |
| QA-06 | Cancelación de reserva | No implementado — issue #21 |
| QA-07 | Finalización de reserva | No implementado — issue #21 |
| QA-08 | Restricción de acceso por roles (HTTP 403) | Aprobado |

**Resumen:** 5 casos aprobados, 1 fallido y 2 correspondientes a funcionalidades no implementadas.

El principal defecto corresponde a QA-04: el sistema permitió registrar dos reservas en estado `PENDIENTE_PAGO` para la máquina M-01 el 01/12/2026, con horarios superpuestos de 00:02–01:02 y 00:07–01:07. Esta situación incumple la regla de negocio definida en CU-05 y se encuentra vinculada a la issue #21.

Las funcionalidades de cancelación y finalización de reservas requieren implementación. La evidencia de todas las pruebas se encuentra en `docs/matriz-qa.md` y en las capturas de `docs/imagenes/`.

### 7.5. Resultado

Las pruebas automatizadas y el pipeline CI aportaron evidencia sobre la compilación y el comportamiento de los componentes evaluados.

Sin embargo, el resultado exitoso del CI no garantiza que todos los flujos funcionales estén completos.

Por ello, la validación final debe complementarse con pruebas manuales, registro de defectos y evidencias de ejecución.

## 8. Resultados, evidencias y conclusiones

### 8.1. Resultados del trabajo colaborativo

Durante los avances APF1, APF2, APF3 y Proyecto Final, el equipo LanReserve utilizó herramientas de desarrollo colaborativo para planificar, implementar, integrar y documentar el sistema.

Los principales resultados documentados fueron:

| Área | Resultado |
|---|---|
| Organización | Se distribuyeron las responsabilidades entre seis integrantes. |
| Control de versiones | Se utilizaron Git, GitHub, ramas y commits. |
| Integración | Se gestionaron contribuciones mediante Pull Requests hacia `develop`. |
| Colaboración | Se documentaron revisiones y resolución de conflictos. |
| Mantenimiento | Se eliminaron 25 de 28 ramas durante el APF3. |
| Refactorización | Se mejoraron componentes CSS, backend y navegación. |
| Integración continua | Se ejecutaron verificaciones automatizadas mediante GitHub Actions. |
| Pruebas | 51 pruebas automatizadas verificadas en GitHub Actions, además de 8 casos funcionales documentados en la matriz QA. |
| Gestión | Se utilizó GitHub Projects como tablero Kanban. |
| Documentación | Se elaboraron informes APF2, APF3 y el presente informe final. |

### 8.2. Evidencias del proyecto

Las evidencias del trabajo realizado se encuentran en el repositorio:

**Repositorio:** https://github.com/Samuel7-A/Proyecto-HD

**Documentación:**
- `docs/informe-apf2.md`
- `docs/informe-apf3.md`
- `docs/poda-de-ramas.md`
- `docs/informe-final.md`
- `docs/matriz-qa.md`

**Pull Requests relevantes:**
- https://github.com/Samuel7-A/Proyecto-HD/pull/23
- https://github.com/Samuel7-A/Proyecto-HD/pull/32
- https://github.com/Samuel7-A/Proyecto-HD/pull/34
- https://github.com/Samuel7-A/Proyecto-HD/pull/36
- https://github.com/Samuel7-A/Proyecto-HD/pull/38
- https://github.com/Samuel7-A/Proyecto-HD/pull/39
- https://github.com/Samuel7-A/Proyecto-HD/pull/42
- https://github.com/Samuel7-A/Proyecto-HD/pull/44
- https://github.com/Samuel7-A/Proyecto-HD/pull/50
- https://github.com/Samuel7-A/Proyecto-HD/pull/51

**Integración continua:**
https://github.com/Samuel7-A/Proyecto-HD/actions

Las capturas incluidas en las secciones anteriores corresponden a evidencias históricas del desarrollo.

### 8.3. Conclusiones

1. Git y GitHub facilitaron la colaboración de los seis integrantes mediante un historial verificable de cambios y contribuciones.

2. El uso de Pull Requests, revisiones y verificaciones de CI permitió controlar la integración de cambios y atender observaciones antes de incorporarlos a `develop`.

3. La poda de ramas realizada durante el APF3 permitió reducir las referencias remotas de 28 a 3 en ese momento, manteniendo el historial integrado.

4. Las refactorizaciones mejoraron la organización del código y facilitaron el mantenimiento de componentes del frontend y backend.

5. GitHub Projects permitió organizar las tareas del APF3 y relacionarlas con los issues del repositorio.

6. Las pruebas automatizadas aportaron evidencia sobre los componentes verificados, pero no sustituyen las pruebas funcionales del sistema completo.

### 8.4. Recomendaciones

- Configurar reglas de protección para main y develop, incluyendo revisiones aprobatorias obligatorias y verificaciones de CI, manteniendo el check build existente en develop.
- Continuar utilizando Pull Requests y revisiones de código.
- Actualizar la documentación después de cada integración importante.
- Registrar los resultados reales de las pruebas funcionales.
- Corregir los defectos pendientes antes de declarar el sistema completamente funcional.
- Mantener las evidencias organizadas y vinculadas con sus respectivos issues y Pull Requests.
