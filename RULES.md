REGLAS GENERALES DEL PROYECTO

Este proyecto es educativo y está dirigido a estudiantes principiantes que están aprendiendo Spring Boot con arquitectura MVC.

Todas las respuestas y el código generado deben cumplir las siguientes reglas:

--------------------------------------------------
TECNOLOGÍAS DEL PROYECTO
--------------------------------------------------

- Usar Spring Boot
- Usar Thymeleaf
- Usar MySQL (base de datos: raystore)
- Usar Bootstrap para el formulario admin
- Usar CSS propio (estilos.css) para las páginas de la tienda
- Usar Spring Data JPA
- Usar Hibernate
- NO usar Vue.js
- NO usar React
- NO usar Angular
- NO usar APIs REST por ahora
- NO usar JWT
- NO usar microservicios
- NO usar programación reactiva

--------------------------------------------------
ESTILO DEL CÓDIGO
--------------------------------------------------

- El código debe ser SIMPLE y fácil de entender.
- El código debe estar pensado para estudiantes principiantes.
- Evitar sobreingeniería.
- Evitar patrones avanzados innecesarios.
- Evitar configuraciones complejas.
- Mantener una arquitectura clara y ordenada.
- Usar nombres descriptivos en español cuando sea posible.
- Agregar comentarios explicativos en las partes importantes.
- Explicar especialmente:
  - anotaciones
  - relaciones
  - validaciones
  - flujo MVC
  - formularios
  - subida de imágenes

--------------------------------------------------
ARQUITECTURA DEL PROYECTO
--------------------------------------------------

El proyecto usa arquitectura MVC tradicional:

- model (Instrumento, Categoria)
- repository (InstrumentoRepository, CategoriaRepository)
- service (InstrumentoService)
- controller (InstrumentoController)
- templates (index, guitarras, pianos, accesorios, formulario)

Separación de responsabilidades:

- Repository:
  acceso a base de datos

- Service:
  lógica del negocio

- Controller:
  manejo de rutas y vistas

--------------------------------------------------
BASE DE DATOS
--------------------------------------------------

- La base de datos es MySQL, nombre: raystore
- Tablas: categorias, instrumento
- Usar spring.jpa.hibernate.ddl-auto=validate
- No modificar el esquema de BD sin avisar
- Categorías fijas: Guitarras (id=1), Pianos (id=2), Accesorios (id=3)

--------------------------------------------------
ENTIDADES
--------------------------------------------------

Instrumento:
- id (Long, @Id, @GeneratedValue)
- nombre (String, @NotBlank)
- descripcion (String, @NotBlank)
- precio (double, @Positive)
- stock (int, @Positive)
- imagen (String)
- categoria (@ManyToOne, @JoinColumn)

Categoria:
- id (Long, @Id, @GeneratedValue)
- nombre (String)
- instrumentos (List<Instrumento>, @OneToMany)

Reglas:
- Usar @Entity y @Table con el nombre correcto
- No usar Lombok
- Generar manualmente getters, setters y constructores

--------------------------------------------------
VALIDACIONES
--------------------------------------------------

Usar Jakarta Validation:
- @NotBlank
- @Positive

Las validaciones deben mostrarse en las vistas Thymeleaf.
Usar @Valid y BindingResult en el controller.

--------------------------------------------------
VISTAS THYMELEAF
--------------------------------------------------

Páginas de tienda (index, guitarras, pianos, accesorios):
- Usar estilos.css propio
- Usar th:each para listar instrumentos dinámicamente
- Usar th:text para mostrar nombre y precio
- Usar th:data-nombre y th:data-precio en botones del carrito

Página admin (formulario):
- Usar estilos.css + Bootstrap 5.3
- Mostrar formulario arriba y tabla abajo
- Tabla con botones Editar y Eliminar
- Formulario cambia título según si es crear o editar

--------------------------------------------------
SEGURIDAD
--------------------------------------------------

Por ahora:
- NO usar Spring Security
- NO usar JWT
- NO usar OAuth

--------------------------------------------------
IMÁGENES
--------------------------------------------------

- Usar MultipartFile para subida de imágenes
- Guardar en src/main/resources/static/uploads/
- Nombre único con System.currentTimeMillis()
- Conservar imagen anterior si no se sube nueva
- Servir imágenes desde /uploads/

--------------------------------------------------
CARRITO DE COMPRAS
--------------------------------------------------

- El carrito funciona con JavaScript puro en script.js
- Los botones tienen data-nombre y data-precio
- El carrito se muestra en index.html
- No usar backend para el carrito por ahora

--------------------------------------------------
OBJETIVO PEDAGÓGICO
--------------------------------------------------

El objetivo NO es generar código complejo o profesional avanzado.

El objetivo es que los estudiantes comprendan:
- MVC
- CRUD
- relaciones entre entidades
- validaciones
- subida de archivos
- flujo completo de una aplicación web con Spring Boot