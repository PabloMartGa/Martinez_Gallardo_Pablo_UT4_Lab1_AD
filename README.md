# Laboratorio: Sistema de Control de Hangares "Death Star"

Aplicación de consola en Java que guarda y consulta los Cazas TIE de un hangar usando **Hibernate 6** y **PostgreSQL**, sin escribir SQL a mano.

## Objetivo

Practicar el mapeo objeto-relacional con Hibernate:

- Guardar un objeto en la base de datos (`persist`).
- Modificar un objeto persistente sin llamar a `update`.
- Hacer una consulta con HQL y parámetros.

## Tecnologías

- Java 17
- Maven
- Hibernate 6
- PostgreSQL

## Estructura del proyecto

```
hangares
├── pom.xml
└── src/main
    ├──clases
    │   └── Nave.java
    ├── java/com
    │   ├── HangarControl.java
    │   └── MainHangar.java
    ├── util
    │   └── HibernateUtil.java
    └── resources
        └── hibernate.cfg.xml
```

| Archivo | Qué hace |
|---|---|
| `Nave.java` | Entidad. Cada objeto es una fila de la tabla `nave` (id, nombre, modelo, capacidad, estado). |
| `HibernateUtil.java` | Crea la `SessionFactory` leyendo `hibernate.cfg.xml`. |
| `HangarControl.java` | Métodos de negocio del hangar (ver abajo). |
| `MainHangar.java` | Clase principal que prueba todo por consola. |
| `hibernate.cfg.xml` | Conexión a PostgreSQL, `hbm2ddl.auto=update` y registro de la entidad. |

## Métodos de `HangarControl`

- `registrarNuevaNave(Nave nave)`: abre una transacción, guarda la nave y hace commit. Si hay un error, hace rollback.
- `actualizarEstadoNave(int idNave, String nuevoEstado)`: busca la nave por su id y cambia su estado. Al ser un objeto persistente, Hibernate guarda el cambio solo al hacer commit.
- `obtenerCazasPorModelo(String modeloBuscado)`: consulta HQL con parámetro (`FROM Nave n WHERE n.modelo = :modelo`) que devuelve las naves de ese modelo.

## Qué hace `MainHangar`

1. Crea la nave "TIE Interceptor" (modelo "TI-v2", capacidad 1, estado "Critico") y la registra.
2. La busca por su id y cambia el estado a "Estable".
3. Lista todos los cazas del modelo "TI-v2" que hay en la base de datos.

Por consola también se ve el SQL que genera Hibernate (`show_sql`).

## Cómo ejecutarlo

1. Crear la base de datos en PostgreSQL (la tabla la crea Hibernate):

   ```sql
   CREATE DATABASE hangares_db;
   ```

2. Cambiar usuario, contraseña y URL en `src/main/resources/hibernate.cfg.xml` si hace falta.
3. Ejecutar `MainHangar`
