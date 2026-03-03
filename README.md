# Proyecto 1 - Code First (API desde el código)

Este proyecto implementa una API REST utilizando el enfoque **Code First**, donde el contrato OpenAPI se genera automáticamente a partir del código Java.

---

## Tecnologías utilizadas

- **Build Tool:** Maven (Maven Wrapper incluido)
- **Java:** 17+
- **Framework:** Quarkus
- **Base de datos:** H2 (en memoria)

### Extensiones utilizadas

- SmallRye OpenAPI  
- Hibernate Validator  
- Hibernate ORM with Panache  
- REST  
- REST Jackson  
- JDBC Driver - H2  

---

## Ejecución en modo desarrollo

Para ejecutar la aplicación en modo desarrollo (con hot reload):

```bash
./mvnw quarkus:dev
```

La aplicación quedará disponible en:

```
http://localhost:8080
```

---

## Documentación Swagger

Para visualizar la documentación interactiva Swagger UI:

```
http://localhost:8080/q/swagger-ui/
```

Desde ahí puedes probar los endpoints directamente.

---

## Descargar contrato OpenAPI (YAML)

Para obtener el contrato generado automáticamente:

```
http://localhost:8080/q/openapi?format=yaml
```

También puede generarse automáticamente durante el build.

---

## Build completo del proyecto

Para:

- Verificar que no existan errores
- Ejecutar pruebas
- Generar el archivo OpenAPI
- Generar el .JAR ejecutable

Ejecutar:

```bash
./mvnw clean package
```

Esto generará:

```
target/gestion-activos-1.0.0-SNAPSHOT.jar
```

Y el contrato OpenAPI en:

```
target/openapi/openapi.yaml
```

---

## Estructura del proyecto

```
src/main/java/com/acmoed/api
│
├── model      → Entidades JPA y Enums
├── dto        → Objetos Request y Response
└── resource   → Endpoints REST
```

---

## Enfoque Code First

En este proyecto:

- La API se define en código Java.
- OpenAPI se genera automáticamente.
- Swagger UI permite probar los endpoints.
- El contrato puede exportarse a YAML para evolucionar a Contract First.

---

## Comandos útiles

Modo desarrollo:

```bash
./mvnw quarkus:dev
```

Build completo:

```bash
./mvnw clean package
```

Ejecutar el JAR generado:

```bash
java -jar target/gestion-activos-1.0.0-SNAPSHOT.jar
```

---

## Objetivo del proyecto

Demostrar el enfoque **Code First** en Quarkus, generando automáticamente el contrato OpenAPI a partir de:

- Entidades
- DTOs
- Anotaciones REST
- Validaciones

Preparando el camino para una futura transición a **Contract First**.