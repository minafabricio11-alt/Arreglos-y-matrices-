# Sistema de Gestión Académica y Planificación de Rutas

Proyecto base para Programación III.

## Tecnologías
- Java 17, Spring Boot 3.4.2 y Maven.
- MongoDB mediante Spring Data MongoDB.
- Python 3 para implementaciones complementarias de arreglos y matrices.

## Requisitos previos
- JDK 17 o superior.
- Maven 3.9 o superior.
- MongoDB local o una URI de MongoDB Atlas.

## Ejecutar
1. Inicie MongoDB.
2. Entre a `backend/`.
3. Ejecute `mvn spring-boot:run`.
4. La API queda disponible en `http://localhost:8080`.

También puede configurar `MONGODB_URI` con la URI de su instancia.

## Endpoints iniciales
- `POST /api/estudiantes`
- `GET /api/estudiantes`
- `GET /api/estudiantes/{id}`
- `DELETE /api/estudiantes/{id}`

Ejemplo de JSON para registrar:
```json
{
  "id": "2024001",
  "nombre": "Ana Maria Gomez",
  "email": "ana.gomez@universidad.edu",
  "semestre": 3
}
```

## Estado
Esta es la primera base ejecutable del proyecto, no la entrega final completa.
Faltan por integrar y probar las funcionalidades de materias, prerrequisitos,
inscripciones, colas persistentes, batch CSV, reportes, deshacer/rehacer,
navegación de reportes, documentación UML y manual de usuario.

## Nota académica
El PDF del curso exige arreglos/matrices nativos de Java y además menciona
código Python para arreglos y matrices. Por eso se incluyen implementaciones
complementarias en Python sin sustituir las estructuras Java requeridas.
