# Java JDBC Example: Database Table Management

Este proyecto es un ejemplo simple en Java que utiliza JDBC para conectarse a una base de datos MariaDB/MySQL, crear una tabla, insertar datos y consultarlos.

## Requisitos

1. **Java 8 o superior** instalado.
2. **Maven** configurado para gestionar dependencias.
3. **MariaDB o MySQL** corriendo en un contenedor Docker o de forma local.
4. Dependencia de MariaDB/MySQL Connector configurada en `pom.xml`.

## Configuración del contenedor MariaDB con Docker

Ejecuta el siguiente comando para iniciar una instancia de MariaDB con Docker:

```bash
docker run --name mariadb -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=mi_base -p 3306:3306 -d mariadb:latest
