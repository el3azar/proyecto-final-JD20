# API REST de Tienda - Reto Final KODIGO 🚀

Esta es una API RESTful desarrollada como proyecto final para el **Bootcamp Java Developer 20** de la academia **KODIGO**. La aplicación simula el backend de un sistema de gestión de tienda, permitiendo administrar clientes, productos y la facturación de ventas.

## Acerca del Autor

*   **Desarrollador:** OTONIEL ELEAZAR RIVAS NÁJERA
*   **Formación:** Estudiante del **BOOTCAMP JAVA DEVELOPER 20**
*   **Academia:** **ACADEMIA KODIGO**

---

## 📋 Descripción del Proyecto

El objetivo principal de esta API es proporcionar un sistema robusto y centralizado para manejar las operaciones clave de una tienda. Implementa una arquitectura limpia y sigue las mejores prácticas de desarrollo con Spring Boot, incluyendo una capa de servicio para la lógica de negocio, manejo de excepciones centralizado y el uso de DTOs para la transferencia de datos.

### ✨ Características Principales

*   **Gestión de Clientes:** CRUD completo para clientes, con validación de datos y prevención de registros duplicados por DUI.
*   **Gestión de Productos:** CRUD completo para productos, incluyendo validaciones de precio y nombre.
*   **Sistema de Facturación:** Creación de facturas que asocian a un cliente con múltiples productos y cantidades, calculando automáticamente subtotales y totales.
*   **Consulta Personalizada:** Endpoint de búsqueda de productos flexible que permite encontrar ítems por su nombre (búsqueda parcial, insensible a mayúsculas/minúsculas).
*   **Validación de Datos:** Uso de `Jakarta Bean Validation` en la capa de DTOs para asegurar la integridad de los datos entrantes.
*   **Manejo de Errores Centralizado:** Implementación de un `GlobalExceptionHandler` para proporcionar respuestas de error claras y consistentes (`400 Bad Request`, `404 Not Found`, `409 Conflict`).

## 💻 Tecnologías Utilizadas

*   **Lenguaje:** Java 17
*   **Framework:** Spring Boot 3.x
*   **Persistencia:** Spring Data JPA (Hibernate)
*   **Base de Datos:** PostgreSQL
*   **Gestor de Dependencias:** Maven
*   **Utilidades:**
    *   Lombok (para reducir código boilerplate)
    *   ModelMapper (para el mapeo entre Entidades y DTOs)

---

## ⚙️ Instalación y Puesta en Marcha

Sigue estos pasos para configurar y ejecutar el proyecto en tu entorno local.

### Prerrequisitos

*   Tener instalado Java 17 (JDK).
*   Tener instalado Maven.
*   Tener una instancia de PostgreSQL en ejecución.
*   Un IDE de tu preferencia (Ej. IntelliJ IDEA, VSCode).
*   Un cliente de API como Insomnia o Postman.

### Pasos de Instalación

1.  **Clonar el repositorio:**
    ```bash
    git clone https://github.com/el3azar/proyecto-final-JD20.git
    cd proyecto-final-JD20
    ```

2.  **Crear la Base de Datos:**
    Abre tu cliente de PostgreSQL (como pgAdmin) y ejecuta el siguiente comando para crear la base de datos:
    ```sql
    CREATE DATABASE apitienda_db;
    ```

3.  **Configurar la conexión a la Base de Datos:**
    Abre el archivo `src/main/resources/application.properties` y modifica las siguientes líneas con tus credenciales de PostgreSQL:
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/apitienda_db
    spring.datasource.username=tu_usuario_postgres
    spring.datasource.password=tu_contraseña_postgres
    ```

4.  **Construir el proyecto:**
    Usa Maven para descargar las dependencias y compilar el proyecto.
    ```bash
    mvn clean install
    ```

5.  **Ejecutar la aplicación:**
    Puedes ejecutar la aplicación usando el siguiente comando de Maven:
    ```bash
    mvn spring-boot:run
    ```
    O directamente desde tu IDE, ejecutando la clase principal `ApitiendaApplication.java`.

6.  **¡Listo!** La API estará disponible en `http://localhost:8080`.

---

## 📖 Documentación de Endpoints

La URL base para todos los endpoints es `http://localhost:8080/api/v1`

### Clientes (`/clientes`)

| Método | URL                        | Descripción                                         | Body de Ejemplo (JSON)                                        |
| :----- | :------------------------- | :-------------------------------------------------- | :------------------------------------------------------------ |
| `GET`  | `/clientes`                | Obtiene una lista de todos los clientes.            | N/A                                                           |
| `GET`  | `/clientes/{id}`           | Obtiene un cliente por su ID.                       | N/A                                                           |
| `POST` | `/clientes`                | Crea un nuevo cliente. Valida que el DUI no exista. | `{ "nombre": "Juan", "apellido": "Perez", "dui": "12345678-9" }` |
| `DELETE` | `/clientes/{id}`         | Elimina un cliente por su ID.                       | N/A                                                           |

### Productos (`/productos`)

| Método | URL                             | Descripción                                                                 | Body de Ejemplo (JSON)                                                           |
| :----- | :------------------------------ | :-------------------------------------------------------------------------- | :------------------------------------------------------------------------------- |
| `GET`  | `/productos`                    | Obtiene una lista de todos los productos.                                   | N/A                                                                              |
| `GET`  | `/productos/{id}`               | Obtiene un producto por su ID.                                              | N/A                                                                              |
| `GET`  | `/productos/buscar/{nombre}`    | **(Consulta Personalizada)** Busca productos por nombre (búsqueda parcial). | N/A                                                                              |
| `POST` | `/productos`                    | Crea un nuevo producto.                                                     | `{ "nombre": "Laptop", "detalle": "Core i7", "precio": 1200.50 }`                |
| `PUT`  | `/productos/{id}`               | Actualiza un producto existente.                                            | `{ "nombre": "Laptop Pro", "detalle": "Core i9", "precio": 1500.75 }`             |
| `DELETE` | `/productos/{id}`             | Elimina un producto por su ID.                                              | N/A                                                                              |

### Facturas (`/facturas`)

| Método | URL                        | Descripción                                         | Body de Ejemplo (JSON)                                                                                                   |
| :----- | :------------------------- | :-------------------------------------------------- | :----------------------------------------------------------------------------------------------------------------------- |
| `GET`  | `/facturas`                | Obtiene una lista de todas las facturas.            | N/A                                                                                                                      |
| `GET`  | `/facturas/{id}`           | Obtiene una factura por su ID.                      | N/A                                                                                                                      |
| `POST` | `/facturas`                | Crea una nueva factura.                             | `{ "numeroFactura": "F-001", "clienteId": 1, "detalleFacturas": [{ "idProducto": 1, "cantidad": 2 }] }`                |
| `DELETE` | `/facturas/{id}`         | Elimina una factura por su ID.                      | N/A                                                                                                                      |

---

## ⚠️ Manejo de Errores

La API utiliza un manejador de excepciones global para proporcionar respuestas de error estandarizadas:

*   **`400 Bad Request`**: Se devuelve cuando fallan las validaciones de datos (ej. un campo requerido está vacío).
*   **`404 Not Found`**: Se devuelve cuando se solicita un recurso que no existe (ej. un cliente con un ID inválido).
*   **`409 Conflict`**: Se devuelve cuando una operación viola una regla de negocio (ej. intentar crear un cliente con un DUI que ya existe).