# AGENTS.md - Proyecto RayStore

> **Nota:** Las reglas específicas para interacciones con IA están documentadas en [RULES.md](./RULES.md).

---

## Descripción General

Aplicación web académica para gestión de tienda de instrumentos musicales desarrollada con Spring Boot y Thymeleaf. Permite realizar operaciones CRUD completas sobre instrumentos, asociar categorías, y gestionar imágenes de los productos.

**Nombre:** miproyectotienda  
**Versión:** 0.0.1-SNAPSHOT  
**Packaging:** JAR

---

## Stack Tecnológico

| Componente | Tecnología |
|------------|------------|
| Framework | Spring Boot 3.5 |
| Lenguaje | Java 25 |
| Persistencia | Spring Data JPA / Hibernate |
| Base de datos | MySQL 8 |
| Plantillas | Thymeleaf |
| Frontend | Bootstrap 5.3 + CSS propio |
| Validación | Bean Validation (Jakarta) |
| Build tool | Maven |

---

## Estructura del Proyecto

```
src/main/java/com/tienda/miproyectotienda/
├── MiproyectotiendaApplication.java      # Clase principal Spring Boot
├── controller/
│   └── InstrumentoController.java        # Endpoints CRUD de instrumentos
├── model/
│   ├── Instrumento.java                  # Entidad principal
│   └── Categoria.java                    # Entidad de categorías
├── repository/
│   ├── InstrumentoRepository.java        # Repositorio JPA de instrumentos
│   └── CategoriaRepository.java          # Repositorio JPA de categorías
└── service/
    └── InstrumentoService.java           # Lógica de negocio de instrumentos

src/main/resources/
├── application.properties                # Configuración de la aplicación
├── static/
│   ├── css/
│   │   └── estilos.css                   # Estilos propios de RayStore
│   ├── js/
│   │   └── script.js                     # Lógica del carrito de compras
│   └── uploads/                          # Directorio para imágenes de instrumentos
└── templates/
    ├── index.html                        # Página de inicio de la tienda
    ├── guitarras.html                    # Listado de guitarras por categoría
    ├── pianos.html                       # Listado de pianos por categoría
    ├── accesorios.html                   # Listado de accesorios por categoría
    └── formulario.html                   # CRUD completo de instrumentos (admin)
```

---

## Funcionalidades Actuales

### Instrumentos (CRUD completo en /formulario)
- **Listar:** Visualización de todos los instrumentos en tabla
- **Crear:** Agregar nuevo instrumento con validación de campos
- **Editar:** Modificar instrumento existente conservando imagen si no se sube nueva
- **Eliminar:** Eliminar instrumento con confirmación

### Categorías
- Relación ManyToOne con instrumentos
- Categorías existentes en BD: Guitarras (id=1), Pianos (id=2), Accesorios (id=3)
- Las páginas de la tienda filtran instrumentos por categoria_id

### Imágenes
- Subida de imágenes de instrumentos con MultipartFile
- Almacenamiento en src/main/resources/static/uploads/
- Nombre único generado con System.currentTimeMillis()

### Tienda pública
- index.html → muestra todos los instrumentos
- guitarras.html → filtra por categoria_id = 1
- pianos.html → filtra por categoria_id = 2
- accesorios.html → filtra por categoria_id = 3
- Carrito de compras funcional con JavaScript (localStorage)

---

## Configuración

### application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/raystore?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=1234
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect

spring.thymeleaf.cache=false
spring.thymeleaf.encoding=UTF-8

spring.web.resources.static-locations=classpath:/static/,file:src/main/resources/static/
spring.servlet.multipart.max-file-size=5MB
spring.servlet.multipart.max-request-size=5MB

server.port=8080
```

### Base de datos
- Nombre: `raystore`
- Tablas: `categorias`, `instrumento`
- Las categorías se insertan manualmente:
  ```sql
  INSERT INTO categorias (nombre) VALUES ('Guitarras'), ('Pianos'), ('Accesorios');
  ```

---

## Comandos Útiles

### Ejecutar aplicación
```bash
.\mvnw.cmd spring-boot:run
```

### Limpiar y ejecutar
```bash
.\mvnw.cmd clean spring-boot:run
```

### Endpoints principales
| URL | Descripción |
|-----|-------------|
| `http://localhost:8080/` | Página de inicio tienda |
| `http://localhost:8080/guitarras` | Página de guitarras |
| `http://localhost:8080/pianos` | Página de pianos |
| `http://localhost:8080/accesorios` | Página de accesorios |
| `http://localhost:8080/formulario` | Admin CRUD instrumentos |
| `POST /instrumentos/guardar` | Guardar instrumento |
| `GET /instrumentos/editar/{id}` | Editar instrumento |
| `POST /instrumentos/eliminar/{id}` | Eliminar instrumento |

---

## Decisiones de Diseño

### Validaciones
- Nombre: obligatorio (NotBlank)
- Descripción: obligatoria (NotBlank)
- Precio: positivo (Positive)
- Stock: positivo (Positive)

### Gestión de Archivos
- Imágenes guardadas en static/uploads/
- Nombre único con timestamp para evitar colisiones
- Si no se sube nueva imagen, se conserva la anterior

### Estilos
- estilos.css propio con colores darkcyan
- Bootstrap 5.3 solo en formulario admin
- Animación CSS en título principal