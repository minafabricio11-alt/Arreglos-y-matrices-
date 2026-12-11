# Estado honesto del paquete

Este paquete es una base de implementación ampliada, no debe presentarse todavía como entrega final completa. Incluye el arranque Spring Boot, modelos iniciales, CRUD REST de estudiantes, repositorio MongoDB, estructuras base, matriz horaria, matriz de distancias con Dijkstra, endpoint de demostración, scripts Python y pruebas JUnit iniciales.

Antes de entregar aún se deben implementar e integrar: gestión completa de materias y prerrequisitos; inscripción/cancelación y cola de espera; procesamiento CSV; registro y reportes de notas; arreglo fijo Facultad[5]; TreeMap de aulas; deshacer/rehacer real para las operaciones exigidas; navegación de reportes; manejo HTTP centralizado de excepciones; pruebas de integración; UML; manual y justificación final de estructuras.

## Validación local

Se requiere JDK 17+, Maven 3.9+ y MongoDB. En este entorno se verificó que hay un JDK disponible, pero no está instalado Maven; por ello no se afirma que `mvn test` o el empaquetado hayan sido ejecutados aquí.

Comandos en la carpeta `backend`:

```bash
mvn clean test
mvn spring-boot:run
```

Python:

```bash
python -m unittest discover -s python
```
