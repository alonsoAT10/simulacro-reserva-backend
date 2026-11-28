# Simulacro final — Reserva (backend)

**Mauricio Alonso Armas Trujillo — Grupo 5.** Implementación del registro, consulta por dos campos y reporte de Reserva para Arquitectura de Aplicaciones Web. Parte del backend hotelero entregado por el profesor; se conserva el modelo del grupo y los endpoints de apoyo. Huésped, Habitación y las demás tablas son dependencias de datos, no la implementación individual presentada aquí.

## Requisitos

Java 17+, PostgreSQL y conexión a Internet para Maven Wrapper. El frontend está en el repositorio [Frontend de Reserva](https://github.com/alonsoAT10/simulacro-reserva-frontend).

## Base de datos

Crea una base PostgreSQL vacía llamada `simulacro_reserva`, con pgAdmin o psql. Abre el Query Tool conectado a esa base y ejecuta `SQL_postgresql.sql` una sola vez. El script crea las tablas y carga datos de ejemplo; no contiene DROP TABLE. Los huéspedes y habitaciones precargados sirven para registrar reservas.

## Arranque en Windows (PowerShell)

```powershell
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "TU_CLAVE_POSTGRES"
.\mvnw.cmd spring-boot:run
```

La URL por defecto es `jdbc:postgresql://localhost:5432/simulacro_reserva`. Para cambiarla, define `DB_URL`. No subas contraseñas reales al repositorio. En Linux/macOS usa `./mvnw spring-boot:run` con las mismas variables de entorno.

## Endpoints

- `GET /api/util/listaHuespedes`, `/api/util/listaHabitaciones` y `/api/util/listaEstadoReserva`: datos de los selectores.
- `POST /url/reserva`: registra una reserva con huésped, habitación y estado existentes.
- `GET /url/reserva/{id}`: comprueba un registro.
- `GET /url/reserva/consulta?a=1&b=7`: filtra por ID de huésped y estado; ambos son opcionales.
- `GET /url/reserva/reporte`: agrupa el número de reservas por estado para el gráfico.

Importa `Postman_reserva.json` para probarlos con `http://localhost:8091`. Cada POST crea un registro. Ejemplo:

```json
{"huesped":{"idHuesped":1},"habitacion":{"idHabitacion":1},"estadoReserva":{"idDataCatalogo":7},"fechaEntrada":"2027-01-10","fechaSalida":"2027-01-12"}
```

El login de demostración cargado por el SQL usa `expo5` / `Simulacro2026`. Es solo para datos de prueba; los endpoints del ejercicio están abiertos en la base del profesor. Este proyecto es académico y no está configurado para producción.
