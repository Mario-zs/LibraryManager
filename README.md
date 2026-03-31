# Librería - Sistema de Gestión de Inventario

Aplicación de escritorio sencilla y funcional para la gestión del inventario de una **librería independiente**.

Desarrollada en **Java + Swing**, siguiendo la estructura **MVC**.

---

## Características 

- **Interfaz gráfica intuitiva y amigable**.
- **Login básico** con usuario y contraseña (predeterminado: `admin` / `1234`)
- **CRUD completo** de libros:
  - Agregar nuevo libro
  - Editar libro (doble clic en la tabla sobre el libro que se desea editar)
  - Eliminar libro
- Campos por libro:
  - ISBN (con validación básica de ISBN-10 e ISBN-13)
  - Título
  - Autor
  - Editorial
  - Precio
  - Stock (cantidad en inventario)
- **Búsqueda** por título, autor o ISBN
- **Filtro** "Mostrar solo libros disponibles" (stock > 0)
- **Estadísticas en tiempo real**:
  - Total de títulos
  - Valor total del inventario
- **Generación de reportes en PDF** (se guarda automáticamente en el Escritorio)
- Persistencia local con **SQLite** (base de datos `libreria.db` en la carpeta `data/`)
- Datos se cargan automáticamente al iniciar la aplicación
- **Requisitos:**
  - Java 17 o superior

---

## Seguridad y Usuarios
- Login básico con usuario y contraseña.
- Uso de **SHA-256 + SALT** (`FM_2024_SALT`).
- Usuario por defecto: `admin` / `1234`.
- `PreparedStatement` para prevenir **SQL Injection**.
- Validaciones en el lado del servidor y en la interfaz.
- Confirmaciones antes de eliminar o actualizar registros.


---

## Tecnologías utilizadas

- **Java SE**
- **Swing** (Interfaz gráfica)
- **SQLite** (Base de datos embebida)
- **JDBC**
- **Apache PDFBox** (Generación de reportes PDF)

---

## Arquitectura del proyecto

### Paquete `app`
- `Main.java` – Método main.

### Paquete `model`
- `Libro.java` – Modelo de datos del libro.
- `Usuario.java` – Modelo de datos del usuario.

### Paquete `view`
- `Login.java` – Pantalla de inicio de sesión.
- `Principal.java` – Ventana principal con tabla de inventario.
- `AgregarLibro.java` – Diálogo para agregar/editar libros.
- `DialogInfo.java` – Ventanas de ayuda y acerca de.

### Paquete `controller`
- `LoginController.java` – Lógica de autenticación.
- `LibroController.java` – Lógica completa de gestión de libros (CRUD, filtros, validaciones y reporte).

### Paquete `dao`
- `LibroDAO.java` – Acceso a datos de libros.
- `UsuarioDAO.java` – Validación de login.

### Paquete `util`
- `Conexion.java` – Gestión de conexión y creación automática de la base de datos.
- `Seguridad.java` – Generación de hash para contraseñas.
- `GenerarPDF.java` – Clase para generar reportes en PDF.

### Paquete `images`
- `logo.png` – Logo de la aplicación.

---

## Base de Datos

La aplicación utiliza **SQLite**, por lo que **no requiere instalar ningún servidor**.

### Inicialización automática

Al ejecutar la aplicación por primera vez:

- Se crea automáticamente la carpeta **`data/`** en el directorio donde se ejecuta la aplicación.
- Dentro se genera el archivo **`libreria.db`**.
- Se crean las tablas `usuario` y `libros`.
- Se inserta automáticamente el usuario `admin` con contraseña `1234`.

### Ubicación de los datos

Todos los datos se almacenan localmente en: `/data/libreria.db`

### ⚠️ Importante

La base de datos está vinculada a la ubicación desde donde se ejecuta el archivo `.jar`.

Si el archivo `.jar` se mueve a otra carpeta, la aplicación creará automáticamente una nueva base de datos vacía en esa ubicación.

### 🛑 Recomendación

Para evitar pérdida de información:

- Mantén el `.jar` en una ubicación fija, o
- Copia también la carpeta `data/` al mover la aplicación.

---

## Instalación y ejecución

### Forma recomendada

1. Descargar el archivo `Libreria-fat.jar` desde Releases.
2. Ejecutar el archivo `Libreria-fat.jar` haciendo doble clic (o desde terminal: `java -jar Libreria-fat.jar`).

La base de datos se creará automáticamente en la primera ejecución.

**Nota:** La carpeta `data/` se creará en la misma ubicación donde se ejecute la aplicación.

---

## Capturas de pantalla

### Login
![Login](images/screenshots/login.png)

### Inventario
![Inventario](images/screenshots/inventario.png)

### Inventario con filtro de búsqueda activo
![Inventario filtro](images/screenshots/inventarioFiltro.png)

### Agregar libro
![Agregar libro](images/screenshots/agregarLibro.png)

### Editar libro
![Editar libro](images/screenshots/editarLibro.png)

### Reporte PDF
![Reporte](images/screenshots/reporteInventario.png)

Los datos mostrados son de ejemplo y **no corresponden** a precios reales de mercado.

---

## Licencia

### MIT License
Puedes usar, modificar y distribuir este código siempre que incluyas la nota de copyright y licencia.

**Desarrollado por Mario Alberto Melgarejo Villaseñor © 2026**

¡Gracias por usar esta aplicación!
