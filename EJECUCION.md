# Actividad autónoma 1 — Conexión Java y MySQL

El centro de rescate consulta las tablas paciente, veterinario y tratamiento mediante JDBC. El contrato de RepositorioRescate define las tres consultas y RepositorioMySQL las implementa con DriverManager, Connection, Statement y ResultSet. AppBD presenta los objetos obtenidos de la base de datos.

## Ejecutar en Git Bash

Requiere Java 17 o superior, Maven y Docker Desktop en ejecución. Desde la carpeta del repositorio, configura dos contraseñas de prueba propias en la terminal:

```bash
export MYSQL_ROOT_PASSWORD='CAMBIA_ESTA_CLAVE_ROOT'
export MYSQL_PASSWORD='CAMBIA_ESTA_CLAVE_RESCATE'
docker compose up -d --wait
mvn compile exec:java
```

El script init.sql crea las tablas y los registros cuando se inicializa el volumen por primera vez. Los datos se conservan al detener el contenedor con docker compose down. La base de datos usa el puerto local 3306. El programa debe mostrar 3 pacientes, 2 veterinarios y 3 tratamientos.

## Entrega

Repositorio: https://github.com/MateoRodriguez42/Java02

Incluye en el informe las capturas propias de Docker, la consulta de las tablas y la ejecución Java.
