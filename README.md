# 📌 CRM - Sistema de Gestión de Clientes

## 📖 Descripción

Este proyecto consiste en el desarrollo de un **CRM (Customer Relationship Management)**, una aplicación web diseñada para gestionar de forma centralizada la información de clientes, productos, pedidos y usuarios.

El sistema permite a una empresa mejorar la organización de sus datos, optimizar procesos y controlar el acceso mediante autenticación y roles.

---

## 🎯 Características principales

- Gestión completa de clientes (CRUD)
- Gestión de productos
- Gestión de pedidos
- Sistema de autenticación (login)
- Control de acceso por roles (ADMIN / USER)
- Seguridad con contraseñas encriptadas
- Interfaz web con formularios dinámicos
- Arquitectura en capas (MVC)

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java 17+ | Lenguaje principal |
| Spring Boot | Framework principal |
| Spring Data JPA | Persistencia |
| Hibernate | ORM |
| Spring Security | Autenticación y autorización |
| MySQL | Base de datos |
| Thymeleaf | Plantillas web |
| Bootstrap | Estilos y diseño responsive |
| Git & GitHub | Control de versiones |
| IntelliJ IDEA | Entorno de desarrollo |

---

## 🏗️ Arquitectura del proyecto

El proyecto sigue una arquitectura en capas:

```
src/main/java/com/sergi/mi_crm/
├── controller/
├── service/
├── repository/
├── model/
└── config/
```

- **Controller** → Maneja las peticiones HTTP
- **Service** → Contiene la lógica de negocio
- **Repository** → Acceso a la base de datos
- **Model** → Entidades del sistema
- **Config** → Configuración de seguridad

---

## 🗄️ Base de datos

El sistema utiliza una base de datos relacional **MySQL** con las siguientes tablas principales:

- `clientes`
- `productos`
- `pedidos`
- `pedido_detalle`
- `usuarios`

---

## ⚙️ Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/tu-repositorio.git
cd tu-repositorio
```

### 2. Crear la base de datos

```sql
CREATE DATABASE crm_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

### 3. Configurar `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/crm_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

### 4. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

Accede en el navegador:

```
http://localhost:8080
```

---

## 🔐 Seguridad

El sistema implementa **Spring Security** con:

- Login de usuarios
- Encriptación de contraseñas con **BCrypt**
- Control de acceso basado en roles:

| Rol | Permisos |
|---|---|
| `ADMIN` | Acceso completo (crear, editar, eliminar) |
| `USER` | Solo visualización |

---

## 📊 Funcionalidades

### 👤 Gestión de clientes
- Crear, editar y eliminar clientes
- Listado completo con paginación
- Formularios dinámicos con Thymeleaf

### 📦 Gestión de productos
- CRUD completo de productos
- Control de stock y precios

### 🧾 Gestión de pedidos
- Creación de pedidos asociados a clientes
- Relación N:N con productos

### 👥 Gestión de usuarios
- Registro y login
- Asignación de roles y permisos

### 📈 Extras
- Paginación en tablas
- Filtros de búsqueda
- Sección de estadísticas básicas
- Tablón interno (eventos y cursos)

---

## 🚀 Mejoras futuras

- [ ] Panel de estadísticas avanzado
- [ ] Exportación de datos (PDF / Excel)
- [ ] API REST completa
- [ ] Integración con frontend moderno (React / Angular)
- [ ] Sistema de notificaciones internas
- [ ] Dashboard con gráficos

---

## 📄 Licencia

Este proyecto es de uso educativo y ha sido desarrollado como proyecto final del ciclo formativo de **Desarrollo de Aplicaciones Web (DAW)**.

---

## 👨‍💻 Autor

**Sergi**
Proyecto Final DAW