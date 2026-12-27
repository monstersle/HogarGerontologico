# Sistema de Gestión para Hogares Gerontológicos


Heider David Gallego Torres - 20191020142
Nicolas Melo Jaimes - 20221020129
Aplicación de escritorio construida en **Java 17**, **Swing**, **JPA/Hibernate** y **PostgreSQL**, organizada con arquitectura **MVC**.

## Casos de uso cubiertos

- CU-0.0 Ejecutar el programa.
- CU-0.2 Iniciar sesión.
- CU-0.3 Registrarse.
- CU-2.0 Administrar hogares.
- CU-2.1 Crear hogar gerontológico.
- CU-2.3 Consultar hogar.
- CU-2.4 Consultar ocupación.
- CU-3.0 Registrar preinscripción.
- CU-3.1 Registrar datos del acudiente.
- CU-3.2 Registrar datos del adulto mayor.
- CU-3.3 Seleccionar categoría del servicio.
- CU-3.6 Programar entrevista.
- CU-3.7 Programar visita diagnóstica.
- CU-3.9 Aprobar o rechazar aspirante.
- CU-3.10 Asignar categoría o habitación.
- CU-4.0 Administrar adultos mayores.
- CU-4.1 Consultar adulto mayor.

## Estructura

```text
src/main/java/com/hogar/gerontologico
├── config      # Configuración JPA
├── controller  # Controladores MVC
├── dao         # Data Access Objects / Data Mapper simplificado
├── model       # Entidades JPA y enums de dominio
├── service     # Lógica de negocio
├── util        # Validaciones y cifrado de contraseña
└── view        # Interfaz gráfica Java Swing
```

## Requisitos

- Java 17 o superior.
- Maven 3.8 o superior.
- PostgreSQL 13 o superior.

## Configuración de base de datos

1. Crear la base de datos:

```sql
CREATE DATABASE hogar_gerontologico;
```

2. Configurar credenciales. Por defecto usa:

```text
URL: jdbc:postgresql://localhost:5432/hogar_gerontologico
Usuario: postgres
Password: postgres
```

También puede sobrescribir por variables de entorno:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/hogar_gerontologico
export DB_USER=postgres
export DB_PASSWORD=postgres
```

En Windows PowerShell:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/hogar_gerontologico"
$env:DB_USER="postgres"
$env:DB_PASSWORD="postgres"
```

## Ejecución

```bash
mvn clean package
java -jar target/hogar-gerontologico-mvc-1.0.0.jar
```

Usuario inicial creado automáticamente:

```text
Correo: admin@hogar.local
Contraseña: Admin1234
```

## Decisiones de diseño

- Se usa JPA/Hibernate para mapear entidades a PostgreSQL.
- La capa `dao` actúa como Data Mapper simplificado, separando persistencia de la lógica de negocio.
- La capa `service` concentra reglas como validación, aprobación/rechazo de aspirantes y asignación de habitación.
- La capa `view` contiene Swing y no accede directamente a JPA; se comunica con los controladores.
- Las contraseñas se guardan con sal + SHA-256 para evitar texto plano.
