# LanReserve — despliegue, pruebas y cierre

## Arquitectura
Spring Boot 4.1.1, Java 21, Thymeleaf, Docker y MySQL 8.4. La demo academica utiliza datos ficticios. Aplicacion y MySQL se ejecutan en el mismo proyecto Railway; MySQL no requiere acceso publico.

## Desarrollo local
Desde la raiz: `docker compose up -d --build`. La aplicacion usa el perfil `dev`.
Fuera de Docker, con MySQL local, ejecutar desde `lancenterhd`: `./mvnw spring-boot:run -Dspring-boot.run.profiles=dev` (Windows: `.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"`). Las credenciales de desarrollo no deben reutilizarse. No borrar volumenes para actualizar codigo.

## Produccion
- MySQL con volumen persistente, red privada y esquema `lanreserve`.
- Usuario `lanreserve_app` con permisos limitados al esquema; TLS obligatorio. No usar root desde la aplicacion.
- Servicio LanReserve: Dockerfile de `/lancenterhd`, puerto 8080 o PORT de Railway.
- Variables privadas: `SPRING_PROFILES_ACTIVE=prod`, `DB_JDBC_URL=jdbc:mysql://mysql.railway.internal:3306/lanreserve?sslMode=REQUIRED`, `DB_USERNAME=lanreserve_app`, `DB_PASSWORD`, `LANRESERVE_ADMIN_EMAIL`, `LANRESERVE_ADMIN_PASSWORD`, `LANRESERVE_OPERADOR_EMAIL`, `LANRESERVE_OPERADOR_PASSWORD`.
- Contraseñas independientes, nunca en Git, capturas o informe. El inicializador crea las cuentas si no existen; cambiar una variable no cambia la contraseña de una cuenta existente.
- TLS REQUIRED cifra JDBC pero no valida la identidad del certificado; para operacion real, configurar CA y VERIFY_IDENTITY.
- Hibernate usa ddl-auto=update para la demo; para operacion real, migraciones versionadas y copias verificadas.
- Configurar Healthcheck Path=/ y dominio HTTPS solo para la aplicacion. Controlar consumo de creditos y respaldos.

## CI/CD y release
CI: `.github/workflows/build.yml` ejecuta Maven y publica el JAR. El Dockerfile omite las pruebas durante la construccion de imagen; las pruebas se ejecutan en CI y localmente.
1. PR #49, #50, #51 y #55 integrados en develop; incorporar sus cambios a la release.
2. Ejecutar `mvnw clean verify` en el codigo integrado.
3. Preparar `release/v0.3.0` desde develop y abrir PR hacia main; integrar tras revision y CI satisfactorios.
4. El job deploy de build.yml se ejecuta solo tras build exitoso en push a main. Usa Railway CLI, el secreto RAILWAY_TOKEN (token de proyecto limitado a production), el servicio LanReserve existente y lancenterhd como raiz. No habilitar un segundo autodeploy nativo para evitar duplicados. Verificar deployment SUCCESS y mensaje GitHub con el SHA en Railway; registrar evidencia en la release.
5. Publicar tag/release v0.3.0 sobre el commit aprobado de main tras las pruebas. Un despliegue manual CLI no equivale a CD verificado.

## Evidencias del 30/11/2026
- PR #48 integrado; rama eliminada automaticamente.
- PR #49, #50 y #51: CI satisfactorio en las revisiones comprobadas antes de esta guia; pendientes de revision.
- Prueba conjunta local: commit 2922a4b, 46 pruebas, 0 fallos, 0 errores, 0 omitidas.
- Despliegue privado manual 848b057d: Spring Boot arranco en 7.205 segundos.
- MySQL 8.4.13 online; tablas maquinas, reservas y usuarios; 6 maquinas, 1 ADMIN, 1 OPERADOR y 0 reservas inicialmente.
- GET /, /auth/login, /auth/registro y /cliente/disponibilidad: HTTP 200 desde el contenedor.
- Healthcheck `/` con tiempo maximo de 120 segundos, redepliegue b00109a0 en estado SUCCESS.
- Dominio HTTPS https://lanreserve-production.up.railway.app; GET / desde navegador externo con HTTP 200. MySQL permanece privado.
- Pendientes de confirmar: autenticacion en navegador, pruebas funcionales de los tres roles, CD y release.

## Prueba funcional de aceptacion
Con un cliente ficticio, registrar cuenta, iniciar sesion, consultar maquinas, crear una reserva valida y verla en historial. Cerrar sesion. Entrar como operador, comprobar reserva pendiente, validar pago y verificar estado PAGADO. Entrar como administrador y verificar indicadores. Confirmar que un cliente no accede a /admin/panel ni /operador/consola. Comprobar rechazo de POST sin CSRF. No usar datos personales reales.

## Limitaciones
La version auditada permite registro y autenticacion, consulta y reserva web, historial, registro de cliente presencial, validacion de pago simulado y marcado de inasistencia, y panel de lectura. El PR #55 agrega validacion de solapamientos y bloqueo transaccional por maquina; sigue pendiente validar todos los casos en MySQL y completar las reglas de fechas y horarios; cancelacion, finalizacion, reserva presencial completa, CRUD de maquinas/tarifas y activacion por codigo (#11) siguen pendientes. La issue #11 requiere acuerdo del equipo y rediseño seguro (expiracion, almacenamiento protegido y limite de intentos). No presentar esta demo como sistema comercial listo para datos reales.


## Actualizacion de cierre

- PR #55 aprobado e integrado; CI de develop: 67 pruebas, 0 fallos, 0 errores, 0 omitidas.
- CD configurado como job dependiente de build; el exito del build de Railway no sustituye comprobar el estado SUCCESS y el healthcheck del nuevo deployment.
- La issue #11 sigue planificada por seguridad y alcance. La #21 no se considera completamente resuelta.
- Consultar las notas de release para evidencia del despliegue y QA final.
