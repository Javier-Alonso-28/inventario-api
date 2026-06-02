# 📦 Inventario API

API REST para gestión de inventario de pequeños negocios.
Construida con Spring Boot 3 y MySQL.

## 🚀 Tecnologías
- Java 17
- Spring Boot 3
- Spring Data JPA
- MySQL
- Lombok

## ⚙️ Configuración
1. Clonar el repositorio
2. Crear base de datos `inventario_db` en MySQL
3. Configurar `application.properties` con tus credenciales
4. Ejecutar el proyecto

## 📌 Endpoints
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/productos | Listar todos |
| GET | /api/productos/{id} | Buscar por ID |
| POST | /api/productos | Crear producto |
| PUT | /api/productos/{id} | Actualizar producto |
| DELETE | /api/productos/{id} | Eliminar producto |

## ✅ Validaciones
- Nombre no puede estar vacío
- Precio no puede ser negativo
- Stock no puede ser negativo
