# API - CRUD

**Esperanza Chavez Edwin Alexis** -  **Programacion Web**

Una API REST con Spring y SQLite para hacer peticiones por api referentes a acciones crud.

## 🚀 Funcionalidades
- **Autenticación:** Sistema de registro y login con generación de tokens JWT.
- **CRUD:** Operaciones completas para gestionar materias (Subjects).

## 🛠 Tecnologías
- **Backend:** Java, Spring Boot, Spring Security.
- **Base de Datos:** SQLite.
- **Seguridad:** JWT (JSON Web Token).
- **Herramientas:** Maven, Lombok.

## 🔐 Autenticación
Para acceder a los endpoints protegidos, es necesario incluir el token en los headers de la petición:
`Authorization: Bearer <tu_token_aqui>`



## 📸 Documentación de Endpoints

### 1. Registro
Endpoint para crear un nuevo usuario.
![registro](https://i.postimg.cc/cL5Jt7KK/Captura-de-pantalla-2026-07-20-153802.png)

### 2. Login
Endpoint para obtener el token de acceso.
![login](https://i.postimg.cc/cL5Jt7KK/Captura-de-pantalla-2026-07-20-153802.png)

### 3. Operaciones CRUD (Subjects)
Todas las operaciones requieren el token JWT en el header `Authorization`.

- **Listar todas las materias (GET):**
  ![read](https://i.postimg.cc/8cy2X4g5/Captura-de-pantalla-2026-07-20-154427.png)

- **Crear nueva materia (POST):**
![create](https://i.postimg.cc/G2LS0DQP/image.png)

- **Actualizar materia (PUT):**
![update](https://i.postimg.cc/4xp8mP29/image.png)

- **Eliminar materia (DELETE):**
![delete](https://i.postimg.cc/wxWnpwnb/Captura-de-pantalla-2026-07-20-154653.png)

