# Mapeo de casos de uso a módulos del programa

| Caso de uso | Implementación |
|---|---|
| CU-0.0 Ejecutar programa | `Main.java`, `LoginFrame.java` |
| CU-0.2 Iniciar sesión | `AuthController`, `AuthService`, `LoginFrame` |
| CU-0.3 Registrarse | `RegisterDialog`, `AuthController`, `AuthService` |
| CU-2.0 Administrar hogares | `HogarPanel`, `HogarController`, `HogarService` |
| CU-2.1 Crear hogar gerontológico | Formulario superior izquierdo de `HogarPanel` |
| CU-2.3 Consultar hogar | Tabla de hogares en `HogarPanel` |
| CU-2.4 Consultar ocupación | Tabla de habitaciones con ocupación en `HogarPanel` |
| CU-3.0 Registrar preinscripción | `PreinscripcionPanel`, `PreinscripcionController`, `PreinscripcionService` |
| CU-3.1 Registrar datos del acudiente | Campos de acudiente en `PreinscripcionPanel` |
| CU-3.2 Registrar datos del adulto mayor | Campos de adulto mayor en `PreinscripcionPanel` |
| CU-3.3 Seleccionar categoría del servicio | Combo de categoría en `PreinscripcionPanel` |
| CU-3.6 Programar entrevista | Botón `Programar entrevista` |
| CU-3.7 Programar visita diagnóstica | Botón `Programar visita` |
| CU-3.9 Aprobar o rechazar aspirante | Botones `Aprobar y asignar` / `Rechazar` |
| CU-3.10 Asignar categoría o habitación | Combo de habitaciones disponibles y método `aprobarYAsignar` |
| CU-4.0 Administrar adultos mayores | `AdultoMayorPanel` |
| CU-4.1 Consultar adulto mayor | Búsqueda y tabla de adultos mayores |
