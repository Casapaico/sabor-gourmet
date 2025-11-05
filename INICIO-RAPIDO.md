# 🚀 Guía Rápida de Inicio - Sabor Gourmet

## ⚡ Inicio Rápido (5 minutos)

### 1. Requisitos Previos
```bash
✓ JDK 17+
✓ Maven 3.6+
✓ MySQL 8.0+ (usuario: root, contraseña: root)
✓ IntelliJ IDEA (recomendado)
```

### 2. Importar Proyecto en IntelliJ IDEA

1. **Abrir IntelliJ IDEA**
2. **File → Open** → Seleccionar la carpeta `sabor-gourmet`
3. IntelliJ detectará automáticamente que es un proyecto Maven
4. Esperar a que descargue las dependencias (barra de progreso abajo)

### 3. Configurar MySQL

**Opción A: Automático (Recomendado)**
- Solo asegúrate de que MySQL esté corriendo
- La base de datos se creará automáticamente

**Opción B: Manual**
```sql
CREATE DATABASE sabor_gourmet;
```

### 4. Ejecutar el Proyecto

**Desde IntelliJ:**
1. Localizar `SaborGourmetApplication.java`
2. Click derecho → **Run 'SaborGourmetApplication'**
3. Esperar mensaje: "Started SaborGourmetApplication"

**Desde Terminal:**
```bash
cd sabor-gourmet
mvn spring-boot:run
```

### 5. Acceder a la Aplicación

Abrir navegador en: **http://localhost:8080**

## 👤 Usuarios de Prueba

| Usuario   | Contraseña | Rol       |
|-----------|------------|-----------|
| admin     | 123456     | ADMIN     |
| mozo      | 123456     | MOZO      |
| cocinero  | 123456     | COCINERO  |
| cajero    | 123456     | CAJERO    |

## 📋 Checklist de Verificación

- [ ] MySQL corriendo en localhost:3306
- [ ] JDK 17 instalado
- [ ] Maven configurado
- [ ] Proyecto abierto en IntelliJ
- [ ] Dependencias descargadas
- [ ] Aplicación corriendo sin errores
- [ ] Página de login visible

## 🔧 Solución Rápida de Problemas

### Error: "Access denied for user 'root'"
**Solución:** Editar `application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=
```

### Error: "Port 8080 already in use"
**Solución:** Cambiar puerto en `application.properties`:
```properties
server.port=8081
```

### Error: "Failed to configure a DataSource"
**Solución:** Verificar que MySQL está corriendo:
```bash
# Windows
net start MySQL80

# Mac/Linux
sudo systemctl start mysql
```

## 📦 Estructura del Proyecto

```
sabor-gourmet/
├── src/main/java/
│   └── com/restaurant/saborgourmet/
│       ├── aspect/          → AOP Auditoría
│       ├── config/          → Spring Security
│       ├── controller/      → Controladores MVC
│       ├── model/           → Entidades JPA
│       ├── repository/      → Spring Data
│       ├── service/         → Lógica de negocio
│       └── security/        → Autenticación
├── src/main/resources/
│   ├── templates/           → Vistas HTML
│   └── application.properties
├── pom.xml                  → Dependencias Maven
└── README.md                → Documentación completa
```

## 🎯 Funcionalidades Implementadas

✅ **Spring Boot 3** - Framework base
✅ **Spring Security** - Autenticación y autorización por roles
✅ **Spring AOP** - Auditoría automática de operaciones CRUD
✅ **Spring Data JPA** - Persistencia con MySQL
✅ **Thymeleaf + Bootstrap 5** - Interfaz responsive
✅ **CRUD Completo** - Clientes, Mesas, Platos, Pedidos
✅ **Bitácora** - Registro de todas las operaciones
✅ **Roles y Permisos** - ADMIN, MOZO, COCINERO, CAJERO

## 📞 ¿Necesitas Ayuda?

**Documentación Completa:** Ver `README.md`
**Script SQL:** Ver `database.sql` (opcional)
**Configuración:** Ver `application.properties`

## 🎓 Cumplimiento de Requisitos Académicos

✅ **Proyecto Spring Boot creado**
✅ **Anotaciones JPA utilizadas correctamente**
✅ **AOP implementado para auditoría**
✅ **CRUD completo de módulos**
✅ **Spring Security configurado**
✅ **Proyecto desplegable**

---

**Desarrollado para el curso:** Desarrollo de Aplicaciones Web
**Fecha:** Noviembre 2025
**Sistema:** Sabor Gourmet - Gestión de Restaurante
