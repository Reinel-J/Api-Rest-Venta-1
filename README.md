# Ventas

Backend en Spring Boot con H2 para pruebas locales.

## Ejecutar

Desde la carpeta del proyecto:

```bash
./mvnw spring-boot:run
```

Si el puerto `8080` esta ocupado:

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

## Probar H2

Con la aplicacion corriendo, abre:

```text
http://localhost:8080/h2-console
```

Si usaste el puerto `8081`:

```text
http://localhost:8081/h2-console
```

Datos de conexion:

```text
JDBC URL: jdbc:h2:mem:ventasdb
User Name: sa
Password:
```

La contraseña va vacia.

## Ejecutar Tests

```bash
./mvnw test
```
