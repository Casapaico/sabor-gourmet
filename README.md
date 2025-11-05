# Sistema de Gestión de Restaurante "Sabor Gourmet"

## 📋 Descripción

Sistema de gestión empresarial desarrollado con **Spring Boot 3**, **Spring Security**, **AOP (Programación Orientada a Aspectos)** y **MySQL**. Diseñado para gestionar las operaciones básicas de un restaurante: clientes, mesas, platos, pedidos, inventario y ventas.

## 🚀 Tecnologías Utilizadas

- **Spring Boot 3.2.0**
- **Spring Security** (Autenticación y Autorización)
- **Spring Data JPA** (Persistencia)
- **Spring AOP** (Auditoría transversal)
- **Thymeleaf** (Motor de plantillas)
- **Bootstrap 5** (Interfaz responsive)
- **MySQL 8** (Base de datos)
- **Lombok** (Reducción de código boilerplate)
- **Maven** (Gestión de dependencias)

## 📦 Requisitos Previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

1. **JDK 17 o superior**
   ```bash
   java -version
   ```

2. **Maven 3.6+**
   ```bash
   mvn -version
   ```

3. **MySQL 8.0+**
   - Servidor MySQL corriendo en `localhost:3306`
   - Usuario: `root`
   - Contraseña: `root`

4. **IntelliJ IDEA** (recomendado) o cualquier IDE Java

## ⚙️ Instalación y Configuración

### 1. Clonar o Descargar el Proyecto

Descarga el proyecto y ábrelo en IntelliJ IDEA.

### 2. Configurar MySQL

Crea la base de datos (o permite que Spring Boot la cree automáticamente):

```sql
CREATE DATABASE sabor_gourmet CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

**Nota:** El proyecto está configurado con `createDatabaseIfNotExist=true`, por lo que la base de datos se creará automáticamente si no existe.

### 3. Configuración de application.properties

El archivo `src/main/resources/application.properties` ya está configurado con los valores por defecto:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sabor_gourmet?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
```

Si tus credenciales de MySQL son diferentes, modifícalas en este archivo.

### 4. Compilar el Proyecto

En la terminal de IntelliJ o en tu terminal:

```bash
mvn clean install
```

### 5. Ejecutar la Aplicación

#### Opción A: Desde IntelliJ IDEA
1. Abre la clase `SaborGourmetApplication.java`
2. Click derecho → Run 'SaborGourmetApplication'

#### Opción B: Desde la terminal
```bash
mvn spring-boot:run
```

#### Opción C: Ejecutar el JAR
```bash
mvn clean package
java -jar target/sabor-gourmet-1.0.0.jar
```

### 6. Acceder a la Aplicación

Una vez iniciada la aplicación, abre tu navegador en:

```
http://localhost:8080
```

## 👥 Usuarios de Prueba

El sistema se inicializa automáticamente con usuarios predefinidos:

| Usuario   | Contraseña | Rol       | Permisos                                    |
|-----------|------------|-----------|---------------------------------------------|
| admin     | 123456     | ADMIN     | Acceso completo al sistema                  |
| mozo      | 123456     | MOZO      | Clientes, Mesas, Platos, Pedidos            |
| cocinero  | 123456     | COCINERO  | Platos, Pedidos (vista cocina)              |
| cajero    | 123456     | CAJERO    | Ventas, Facturación                         |

## 🔐 Seguridad (Spring Security)

### Roles y Permisos

- **ADMIN**: Acceso total al sistema
- **MOZO**: `/clientes/**`, `/mesas/**`, `/platos/**`, `/pedidos/**`
- **COCINERO**: `/platos/**`, `/pedidos/**`
- **CAJERO**: `/ventas/**`

### Restricciones de Acceso

Las rutas están protegidas mediante anotaciones en la configuración de seguridad:

```java
.requestMatchers("/admin/**").hasRole("ADMIN")
.requestMatchers("/pedidos/**").hasAnyRole("MOZO", "COCINERO", "ADMIN")
.requestMatchers("/ventas/**").hasAnyRole("CAJERO", "ADMIN")
```

## 🎯 Programación Orientada a Aspectos (AOP)

### Aspecto de Auditoría

El sistema implementa **auditoría automática** mediante AOP que registra todas las operaciones CRUD en la tabla `bitacora`:

**Clase:** `AuditoriaAspect.java`

**Funcionamiento:**
- Intercepta métodos `save()` y `delete()` de todos los repositorios
- Registra automáticamente: usuario, acción, tabla, operación, fecha/hora
- Almacena los registros en la tabla `bitacora`

**Ejemplo de registro:**
```
Usuario: admin
Acción: Guardó/Actualizó registro en Cliente
Tabla: Cliente
Operación: SAVE
Fecha/Hora: 2025-11-04 10:30:00
```

## 📊 Estructura del Proyecto

```
sabor-gourmet/
├── src/main/java/com/restaurant/saborgourmet/
│   ├── aspect/           # Aspectos AOP (Auditoría)
│   ├── config/           # Configuraciones (Security, Data Initializer)
│   ├── controller/       # Controladores MVC
│   ├── model/            # Entidades JPA
│   ├── repository/       # Repositorios Spring Data
│   ├── security/         # UserDetailsService personalizado
│   ├── service/          # Lógica de negocio
│   └── SaborGourmetApplication.java
├── src/main/resources/
│   ├── templates/        # Vistas Thymeleaf (HTML)
│   │   ├── clientes/
│   │   ├── mesas/
│   │   ├── platos/
│   │   ├── pedidos/
│   │   ├── login.html
│   │   └── home.html
│   └── application.properties
└── pom.xml
```

## 🗄️ Modelo de Datos

### Entidades Principales

1. **Usuario**: Gestión de usuarios y roles
2. **Bitacora**: Auditoría de acciones
3. **Cliente**: Información de clientes
4. **Mesa**: Control de mesas del restaurante
5. **Plato**: Catálogo de platos y bebidas
6. **Pedido**: Registro de pedidos
7. **DetallePedido**: Ítems del pedido
8. **Factura**: Facturación y pagos
9. **Insumo**: Inventario de insumos
10. **Proveedor**: Gestión de proveedores

### Relaciones Clave

- Cliente → Pedido (1:N)
- Mesa → Pedido (1:N)
- Pedido → DetallePedido (1:N)
- Plato → DetallePedido (1:N)
- Pedido → Factura (1:1)
- Usuario → Bitacora (1:N)

## 🎨 Características Implementadas

✅ **CRUD Completo**
- Clientes
- Mesas
- Platos
- Pedidos

✅ **Seguridad**
- Autenticación con usuario y contraseña
- Contraseñas cifradas con BCrypt
- Autorización basada en roles
- Restricción de rutas por rol

✅ **AOP - Auditoría**
- Registro automático de todas las operaciones CRUD
- Almacenamiento en base de datos (tabla bitacora)
- Trazabilidad completa de acciones

✅ **Interfaz de Usuario**
- Diseño responsive con Bootstrap 5
- Menú de navegación dinámico según rol
- Mensajes flash de éxito/error
- Formularios validados

## 🔧 Solución de Problemas

### Error: "Access denied for user 'root'@'localhost'"

Verifica las credenciales de MySQL en `application.properties`:
```properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

### Error: "Table 'sabor_gourmet.usuarios' doesn't exist"

Asegúrate de que Hibernate esté configurado para crear las tablas:
```properties
spring.jpa.hibernate.ddl-auto=update
```

### Puerto 8080 ya en uso

Cambia el puerto en `application.properties`:
```properties
server.port=8081
```

### Error al iniciar: "Failed to configure a DataSource"

Verifica que el servidor MySQL esté corriendo:
```bash
# Windows
net start MySQL80

# Linux/Mac
sudo systemctl start mysql
```

## 📝 Notas Importantes

1. **Datos de Prueba**: El sistema se inicializa automáticamente con datos de prueba (usuarios, mesas, platos, clientes)

2. **Auditoría AOP**: Todas las operaciones CRUD se registran automáticamente en la tabla `bitacora`

3. **Seguridad**: Las contraseñas se almacenan cifradas usando BCrypt

4. **Diseño Responsive**: La interfaz está optimizada para dispositivos móviles y de escritorio

## 🚀 Próximas Mejoras Sugeridas

- [ ] Módulo de Inventario completo
- [ ] Módulo de Compras a Proveedores
- [ ] Reportes y Dashboard con gráficos
- [ ] Sistema de Reservas
- [ ] Módulo de Delivery
- [ ] Integración con sistemas de pago
- [ ] Exportación de reportes a PDF/Excel
- [ ] Notificaciones en tiempo real

## 📧 Soporte

Para dudas o problemas con el proyecto, contacta al desarrollador o revisa la documentación oficial de:
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Security](https://spring.io/projects/spring-security)
- [Spring AOP](https://docs.spring.io/spring-framework/reference/core/aop.html)

---

**Desarrollado con ❤️ para el curso de Desarrollo de Aplicaciones Web**

© 2025 Sabor Gourmet - Sistema de Gestión de Restaurante
