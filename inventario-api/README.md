# API de Gestión de Inventario Simple (CRUD)

API REST completa para gestión de inventario con Spring Boot, JPA y H2.

## 🚀 Tecnologías

- **Java 25** (compatible con JDK 17+)
- **Spring Boot 4.0.0**
- **Spring Data JPA** - Persistencia
- **H2 Database** - Base de datos en memoria
- **Lombok** - Reducción de boilerplate
- **Bean Validation** - Validación de datos
- **Spring Boot DevTools** - Hot reload
- **Spring Boot Actuator** - Monitoreo

## 📋 Requisitos

- JDK 17 o superior
- Maven (incluido Maven Wrapper)

## 🔧 Instalación y Ejecución

### 1. Verificar Java
```powershell
java -version
```

### 2. Ejecutar la aplicación
```powershell
cd "C:\Repositorios\Proyectos\API de Gestión de Inventario Simple (CRUD)\inventario-api"
.\mvnw.cmd spring-boot:run
```

### 3. Acceder a la aplicación
- **API Base**: http://localhost:8080/api/items
- **Health Check**: http://localhost:8080/actuator/health
- **Actuator Info**: http://localhost:8080/actuator/info

**Nota**: Spring Boot 4.0 no incluye soporte nativo para H2 Console. Para ver los datos:
- Usa los endpoints REST de la API
- Usa herramientas como DBeaver, DataGrip, o IntelliJ Database Tools conectándote a `jdbc:h2:mem:inventario`
- Consulta directamente vía SQL en tests o startup scripts

## 📡 Endpoints API

### Obtener todos los items
```http
GET /api/items
```

### Obtener item por ID
```http
GET /api/items/{id}
```

### Crear nuevo item
```http
POST /api/items
Content-Type: application/json

{
  "nombre": "Laptop Dell XPS",
  "descripcion": "Laptop empresarial de alto rendimiento",
  "cantidad": 15,
  "precio": 1299.99
}
```

### Actualizar item
```http
PUT /api/items/{id}
Content-Type: application/json

{
  "nombre": "Laptop Dell XPS 15",
  "descripcion": "Laptop empresarial actualizada",
  "cantidad": 12,
  "precio": 1399.99
}
```

### Eliminar item
```http
DELETE /api/items/{id}
```

### Buscar items por nombre
```http
GET /api/items/buscar?nombre=laptop
```

### Obtener items con bajo stock
```http
GET /api/items/bajo-stock?cantidad=10
```

## 🧪 Pruebas con cURL (PowerShell)

### Crear un item
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/items" -Method POST -ContentType "application/json" -Body '{"nombre":"Mouse Logitech","descripcion":"Mouse inalámbrico","cantidad":50,"precio":29.99}'
```

### Listar todos los items
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/items" -Method GET
```

### Obtener un item específico
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/items/1" -Method GET
```

### Actualizar un item
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/items/1" -Method PUT -ContentType "application/json" -Body '{"nombre":"Mouse Logitech MX","descripcion":"Mouse ergonómico","cantidad":45,"precio":79.99}'
```

### Eliminar un item
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/items/1" -Method DELETE
```

## 📁 Estructura del Proyecto

```
inventario-api/
├── src/
│   ├── main/
│   │   ├── java/com/OscrDRD/inventario_api/
│   │   │   ├── controller/
│   │   │   │   └── ItemController.java
│   │   │   ├── model/
│   │   │   │   └── Item.java
│   │   │   ├── repository/
│   │   │   │   └── ItemRepository.java
│   │   │   ├── service/
│   │   │   │   └── ItemService.java
│   │   │   └── InventarioApiApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## 🔍 Modelo de Datos

### Item
| Campo | Tipo | Descripción | Validación |
|-------|------|-------------|------------|
| id | Long | ID único (auto-generado) | - |
| nombre | String | Nombre del item | Obligatorio |
| descripcion | String | Descripción detallada | Opcional (max 500) |
| cantidad | Integer | Cantidad en inventario | Obligatorio, >= 0 |
| precio | Double | Precio unitario | Obligatorio, >= 0 |
| fechaCreacion | LocalDateTime | Fecha de creación | Auto-generado |
| fechaActualizacion | LocalDateTime | Última actualización | Auto-actualizado |

## ⚙️ Configuración

La configuración se encuentra en `src/main/resources/application.properties`:

```properties
# Base de datos H2 en memoria
spring.datasource.url=jdbc:h2:mem:inventario
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```

## 🛠️ Comandos Útiles

### Compilar el proyecto
```powershell
.\mvnw.cmd clean install
```

### Ejecutar tests
```powershell
.\mvnw.cmd test
```

### Empaquetar como JAR
```powershell
.\mvnw.cmd package
```

### Ejecutar el JAR generado
```powershell
java -jar target\inventario-api-0.0.1-SNAPSHOT.jar
```

## 📝 Notas

- La base de datos H2 es **en memoria**, los datos se pierden al reiniciar.
- Para producción, cambiar a PostgreSQL, MySQL, etc.
- DevTools permite hot reload durante desarrollo.
- Los logs SQL están habilitados para debug (`spring.jpa.show-sql=true`).
- **Spring Boot 4.0**: La consola H2 web no está disponible nativamente. Usa endpoints REST o herramientas externas.
- **Encoding UTF-8**: Para caracteres especiales en PowerShell, usa `-ContentType "application/json; charset=utf-8"`.

## 🎯 Próximos Pasos

- [ ] Añadir paginación a los endpoints GET
- [ ] Implementar manejo global de excepciones
- [ ] Añadir tests unitarios y de integración
- [ ] Documentar API con Swagger/OpenAPI
- [ ] Añadir seguridad con Spring Security
- [ ] Migrar a base de datos persistente

## 📄 Licencia

Este proyecto es de uso educativo y libre.
