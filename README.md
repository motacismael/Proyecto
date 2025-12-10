# 🎬 Sistema de Gestión Sakila - JavaFX

Aplicación de escritorio con interfaz gráfica JavaFX para gestionar la base de datos Sakila (MySQL). Implementa operaciones CRUD completas con arquitectura ORM personalizada siguiendo el patrón MVC.

## 📋 ¿Qué hace esta aplicación?

Sistema CRUD para gestionar películas, actores, clientes y rentas de la base de datos Sakila con:
- ✅ **Interfaz moderna** con Material Design y tema oscuro
- ✅ **Operaciones CRUD** completas (Crear, Leer, Actualizar, Eliminar)
- ✅ **ORM personalizado** con managers para cada entidad
- ✅ **Conexión MySQL** mediante JDBC
- ✅ **Validación de datos** en tiempo real

## 🏗️ Arquitectura

```
src/main/java/com/sakila/
├── SakilaApp.java          # Aplicación principal
├── controller/             # Controladores JavaFX (MVC)
├── manager/                # Managers ORM (CRUD operations)
├── model/                  # Entidades de la BD
├── core/                   # Clases base (Entity, IDataManager)
└── util/                   # Utilidades (DatabaseManager)
```

## 📦 Requisitos Previos

1. **JDK 11 o superior** ([Descargar](https://adoptium.net/))
2. **Maven** ([Instalación rápida con Chocolatey](#instalación-rápida-de-maven))
3. **MySQL** con base de datos Sakila ([XAMPP](https://www.apachefriends.org/) recomendado)

## 🚀 Guía de Instalación y Ejecución

### Paso 1: Instalar JDK

1. Descarga OpenJDK desde https://adoptium.net/
2. Durante instalación marca:
   - ✅ Set JAVA_HOME variable
   - ✅ Add to PATH
3. Verifica instalación:
   ```bash
   java -version
   ```

### Paso 2: Instalar Maven

**Opción rápida con Chocolatey** (PowerShell como Administrador):

```powershell
# Instalar Chocolatey
Set-ExecutionPolicy Bypass -Scope Process -Force
iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))

# Instalar Maven
choco install maven -y
```

**Opción manual**:
1. Descarga desde https://maven.apache.org/download.cgi
2. Extrae en `C:\Program Files\Apache\maven`
3. Agrega `C:\Program Files\Apache\maven\bin` a la variable PATH

Verifica instalación:
```bash
mvn -version
```

### Paso 3: Configurar Base de Datos Sakila

1. **Instalar XAMPP** y ejecutar MySQL
2. **Descargar Sakila**:
   - Visita: https://dev.mysql.com/doc/sakila/en/
   - Descarga `sakila-db.zip`
3. **Importar en MySQL Workbench**:
   ```sql
   -- En MySQL Workbench conectado a localhost
   -- File → Run SQL Script → sakila-schema.sql
   -- File → Run SQL Script → sakila-data.sql
   
   -- Verificar
   USE sakila;
   SELECT COUNT(*) FROM film; -- Debe mostrar 1000
   ```

4. **Configurar conexión** (archivo `src/main/resources/database.properties`):
   ```properties
   db.url=jdbc:mysql://localhost:3306/sakila?useSSL=false&serverTimezone=UTC
   db.username=root
   db.password=
   db.driver=com.mysql.cj.jdbc.Driver
   ```

### Paso 4: Ejecutar la Aplicación

```bash
cd c:\Users\ismae\Desktop\finalproyect
mvn clean javafx:run
```

La primera ejecución descargará todas las dependencias (puede tardar unos minutos).

## 📚 Uso de la Aplicación

### ➕ Crear Película
1. Click en **"Nuevo"**
2. Completa el formulario (Título, Descripción, Año, Idioma, Rating)
3. Click en **"Guardar"**

### ✏️ Actualizar Película
1. Selecciona una película de la tabla
2. Modifica los campos deseados
3. Click en **"Actualizar"**

### 🗑️ Eliminar Película
1. Selecciona una película de la tabla
2. Click en **"Eliminar"**
3. Confirma la acción

**Nota**: No se pueden eliminar películas con registros relacionados (inventario/rentas).

## 🛠️ Tecnologías

- **Java 11+**: Lenguaje de programación
- **JavaFX 20**: Framework de interfaz gráfica
- **Maven**: Gestión de dependencias
- **MySQL 8**: Base de datos
- **JDBC**: Conectividad con base de datos

## ❓ Solución de Problemas

### Error: "Cannot connect to database"
- Verifica que MySQL esté corriendo en XAMPP
- Revisa las credenciales en `database.properties`

### Error: "Unknown database 'sakila'"
- Importa los scripts `sakila-schema.sql` y `sakila-data.sql`

### Error: "mvn: command not found"
- Cierra y abre una nueva terminal después de instalar Maven
- Verifica que Maven esté en PATH

### Error al eliminar películas
- Solo puedes eliminar películas sin registros relacionados
- Crea una película de prueba para probar la eliminación

## 📄 Licencia

Proyecto educativo para sistemas de gestión de bases de datos.

---

**Desarrollado con ❤️ usando JavaFX + MySQL + ORM personalizado**
