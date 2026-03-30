# Módulo 7 – E-commerce (Portafolio final)

Proyecto final desarrollado con **Spring Boot + Thymeleaf + Spring Security + JPA + H2**.

Cumple con los elementos centrales del módulo:

- Autenticación con roles `ADMIN` y `CLIENT`
- Catálogo de productos
- Carrito de compras con agregar, quitar y actualizar cantidades
- CRUD de productos para administrador
- Persistencia real de usuarios y productos en base de datos H2
- Frontend con Bootstrap
- Validaciones y mensajes básicos de error

## Repositorio público de GitHub


https://github.com/Torfel0312/ecommerce-springboot-portafolio_final

## Requisitos

- Java 17 o superior
- Maven 3.9 o superior
- Navegador web
- IDE recomendado: IntelliJ IDEA o VS Code

## Cómo ejecutar en local

1. Descomprime el proyecto.
2. Abre una terminal dentro de la carpeta `ecommerce-springboot-portafolio`.
3. Ejecuta:

```bash
mvn spring-boot:run
```

4. Abre en el navegador:
   `http://localhost:8080`

## Base de datos

El proyecto usa H2 en archivo local:

- URL consola H2: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:file:./data/ecommerce-db`
- User: `sa`
- Password: *(vacío)*

## Rutas principales

### Públicas

- `/`
- `/catalog`
- `/login`
- `/register`

### Usuario autenticado

- `/cart`

### Administrador

- `/admin`
- `/admin/products/new`
- `/admin/products/edit/{id}`

## Credenciales de prueba

### ADMIN

- Correo: `admin@test.com`
- Clave: `1234`

### CLIENT

- Correo: `user@test.com`
- Clave: `1234`

## Estructura del proyecto

```text
src/main/java/cl/portafolio/ecommerce
├── config
├── controller
├── dto
├── model
├── repository
└── service
```

## Capturas

Las capturas de apoyo están en:
`docs/screenshots/`

## Mejoras sugeridas futuras

- Checkout real
- Órdenes persistentes
- Panel de métricas
- Carga de imágenes local o cloud
- Deploy en Render o Railway
