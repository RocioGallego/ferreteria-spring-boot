# 🔧 Ferretería - Gestión de productos

Aplicación web y API REST para gestionar el inventario de una ferretería, desarrollada con **Java, Spring Boot, Spring Data JPA y Thymeleaf**.

Proyecto de práctica basado en un ejercicio técnico. Lo he reconstruido paso a paso para afianzar la arquitectura en capas y el desarrollo de un CRUD completo.

## ✨ Funcionalidades

- **Interfaz web** (Thymeleaf) para listar, crear, editar y eliminar productos.
- **API REST** con operaciones CRUD completas y respuestas con códigos HTTP adecuados (`200`, `201`, `400`, `404`).
- **Validaciones de negocio** en la capa de servicio:
  - Nombre, marca y categoría obligatorios.
  - Precio mayor que cero.
  - Stock válido.
- Mensajes de error en el formulario cuando los datos no son correctos.
- Diseño responsive con CSS propio.

## 🛠️ Tecnologías

| Área | Tecnología |
|------|-----------|
| Lenguaje | Java 17+ |
| Framework | Spring Boot |
| Persistencia | Spring Data JPA / Hibernate |
| Base de datos | MySQL (XAMPP) |
| Plantillas | Thymeleaf |
| Frontend | HTML5 + CSS3 |
| Pruebas de API | Postman |
| Control de versiones | Git / GitHub |

## 🏗️ Arquitectura

El proyecto sigue una arquitectura en capas, con inyección de dependencias por constructor y programación contra interfaces:

```
src/main/java/com/proyectoferreteria/Ferreteria
├── controller
│   ├── ProductoRestController.java   # Endpoints REST (/api/productos)
│   └── ProductoWebController.java    # Vistas Thymeleaf (/productos)
├── model
│   └── Producto.java                 # Entidad JPA
├── repository
│   └── IProductoRepository.java      # JpaRepository<Producto, Long>
├── service
│   ├── IProductoService.java         # Contrato del servicio
│   └── ProductoService.java          # Lógica de negocio y validaciones
└── FerreteriaApplication.java

src/main/resources
├── static/css/styles.css
├── templates/productos/
│   ├── lista.html
│   └── formulario.html
└── application.properties
```

## 🚀 Cómo ejecutarlo

### Requisitos

- Java 17 o superior
- Maven
- MySQL (por ejemplo, con XAMPP)

### Pasos

1. **Clona el repositorio**
   ```bash
   git clone https://github.com/RocioGallego/ferreteria-spring-boot.git
   cd ferreteria-spring-boot
   ```

2. **Crea la base de datos** en MySQL:
   ```sql
   CREATE DATABASE ferreteriaproyecto;
   ```
   Las tablas se generan automáticamente gracias a `spring.jpa.hibernate.ddl-auto=update`.

3. **Revisa la configuración** en `src/main/resources/application.properties`.
   Por defecto la aplicación se conecta a `jdbc:mysql://localhost:3306/ferreteriaproyecto`
   con el usuario `root` y sin contraseña (configuración habitual de XAMPP).

   Si tu MySQL usa otras credenciales, defínelas como variables de entorno
   antes de arrancar la aplicación:

   - `DB_USERNAME`: usuario de MySQL
   - `DB_PASSWORD`: contraseña de MySQL

4. **Arranca la aplicación**
   ```bash
   mvn spring-boot:run
   ```

5. **Abre en el navegador**: <http://localhost:8080/productos>

## 🌐 Endpoints de la API REST

Base URL: `http://localhost:8080/api/productos`

| Método | Ruta | Descripción | Respuestas |
|--------|------|-------------|-----------|
| `GET` | `/api/productos` | Lista todos los productos | `200` |
| `GET` | `/api/productos/{codProd}` | Busca un producto por código | `200`, `404` |
| `POST` | `/api/productos` | Crea un producto | `201`, `400` |
| `PUT` | `/api/productos/{codProd}` | Edita un producto | `200`, `400` |
| `DELETE` | `/api/productos/{codProd}` | Elimina un producto | `200`, `404` |

### Ejemplo de cuerpo (`POST` / `PUT`)

```json
{
  "nombre": "Llave Francesa 10 pulgadas",
  "marca": "Bahco",
  "categoria": "Llaves",
  "precio": 25.5,
  "stock": 23,
  "descripcion": "Llave ajustable de acero cromado."
}
```

## 🧪 Pruebas con Postman

En la carpeta [`postman/`](./postman) están las peticiones que usé para probar la API (crear, buscar, listar, editar y eliminar productos). Se pueden importar directamente en Postman.

## 🖼️ Capturas

LISTADO DE PRODUCTOS.
 ![Listado de productos](Ferreteria/lista.png)

 FORMULARIO PARA INTRODUCIR UN NUEVO PRODUCTO.
 ![Formulario](Ferreteria/formulario.png)

## 📚 Qué he aprendido

- Diseño de aplicaciones en capas (controller, service, repository).
- Inyección de dependencias en Spring.
- Mapeo de entidades con JPA/Hibernate.
- Desarrollo de un CRUD completo, tanto web como REST.
- Uso de Thymeleaf para renderizar vistas en el servidor.
- Prueba de APIs con Postman y control de versiones con Git.

## 👩‍💻 Autora

Desarrollo realizado por **Rocio Gallego** · [LinkedIn](https://www.linkedin.com/in/rociogallegom) · [GitHub](https://github.com/RocioGallego)
