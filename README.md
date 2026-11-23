# GarageExpress - Gestión Móvil de Inventario, Ventas y Reposición Automotriz

## 1. Nombre del Proyecto
**GarageExpress** (MVP Académico para Taller Mecánico Automotriz).

## 2. Integrantes
- Julio Zuilt y equipo de desarrollo GarageExpress.

## 3. Funcionalidades Principales
- **Autenticación y Roles:** Inicio de sesión y registro de usuarios con persistencia local en Room (`admin` y `asistente`).
- **Panel Principal (Dashboard):** Centro de control con acceso rápido a los 4 módulos principales según el diagrama de arquitectura.
- **Productos e Inventario:** CRUD completo de repuestos, filtrado por categorías, búsqueda en tiempo real, atributos de marca y ubicación física (zona, estante, repisa), además de escáner QR.
- **Movimientos de Stock:** Registro de entradas (compras), salidas (ventas al cliente) y consumos en taller con validación de stock disponible y registro de historial.
- **Ubicación en Bodega:** Consulta y gestión de la posición exacta de los repuestos en el taller.
- **Reposición y Proveedores:** Identificación automática de productos bajo el stock mínimo, cálculo de cantidad sugerida, asociación de proveedores y generación de borrador de correo electrónico.

## 4. Endpoints Utilizados (API Externa y Microservicio de Proveedores)
- **Simulación de API REST / Microservicio de Proveedores:** El sistema incluye un repositorio dedicado (`ProveedorRepository`) que simula un servicio web REST externo o microservicio de proveedores automotrices (Bosch, Brembo, Lubricantes S.A.).
- **Estructura de Datos del Servicio:** Proveedores con código, nombre comercial, correo, teléfono y categoría de suministro, utilizados por el módulo de reposición para agrupar compras y preparar las solicitudes de abastecimiento.

## 5. Pasos para Ejecutar el Proyecto
1. Clonar el repositorio: `git clone https://github.com/JulioZuilt/GarageExpress.git`
2. Abrir **Android Studio** (Koala o superior).
3. Seleccionar **File > Open** y elegir la carpeta `GarageExpress`.
4. Esperar a que Gradle sincronice todas las dependencias.
5. Conectar un dispositivo físico por USB (con depuración USB activada) o iniciar un emulador Android (API 24+).
6. Presionar el botón **Run ( ▶ )** para compilar y ejecutar la aplicación.

## 6. Captura del APK Firmado y Llave (.jks)
- El APK firmado de la aplicación y la llave de firma (`.jks`) se encuentran respaldados y documentados en el repositorio / entrega final del equipo.
- *Generación:* Compilado mediante *Build > Build Bundle(s) / APK(s) > Build APK(s)* utilizando el keystore configurado para producción.

---
*Cuentas de prueba predeterminadas:*
- Admin: `admin` / `123`
- Asistente: `asistente` / `123`
