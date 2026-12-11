# Guion de sustentación — Planificación Académica

> Personaliza los nombres, ejecuta cada demostración y explica únicamente lo que hayas comprobado en tu computador.

## 1. Presentación (30–45 segundos)

“Buenos días. Mi proyecto se llama Sistema de Gestión Académica y Planificación de Rutas de Aprendizaje. Su propósito es apoyar la administración de estudiantes, materias, horarios, notas y recorridos entre edificios de una universidad. Está planteado con programación orientada a objetos, Spring Boot, Java y una base de datos no relacional MongoDB. También aplica estructuras de datos vistas en Programación III.”

## 2. Arquitectura (1 minuto)

“Organicé el backend por responsabilidades: modelo contiene las entidades; repositorio comunica las entidades con MongoDB; servicio concentra las reglas del negocio; controlador expone los endpoints HTTP; estructuras contiene las implementaciones de listas, pilas, colas y matrices; excepciones contiene errores específicos. Esta separación facilita mantener y probar el sistema.”

## 3. Programación orientada a objetos (45 segundos)

“Persona es una clase abstracta con los datos comunes de una persona. Estudiante y Profesor heredan de Persona y redefinen mostrarInformacion. Esto demuestra herencia y polimorfismo. Los atributos se mantienen privados y se acceden mediante métodos públicos, aplicando encapsulamiento.”

## 4. Estructuras de datos (2 minutos)

- “La matriz booleana de 7 por 24 representa los días y horas disponibles de un aula. False significa libre y true reservado. Antes de reservar un bloque, se valida que todas sus horas estén libres.”
- “La matriz de adyacencia guarda las distancias entre edificios. Como el grafo es no dirigido, cada conexión se escribe en las dos posiciones simétricas.”
- “La lista enlazada permite representar secuencias como prerrequisitos e historial de materias.”
- “La cola sigue FIFO: el primero en entrar es el primero en recibir el cupo liberado. Se usa también para procesar solicitudes batch.”
- “La pila sigue LIFO: la última operación registrada es la primera que se deshace. Para rehacer se necesita una segunda pila.”
- “HashMap permite localizar estudiantes por ID y TreeMap permite mantener las aulas ordenadas por clave.”

No afirmes que una estructura está integrada en los flujos de negocio hasta que hayas implementado y probado ese módulo.

## 5. Dijkstra (2 minutos)

“Para encontrar la ruta más corta entre edificios utilizo el algoritmo de Dijkstra sobre una matriz de adyacencia. Inicio asignando distancia cero al origen e infinito a los demás. En cada iteración selecciono el vértice no visitado con menor distancia provisional, reviso sus vecinos y actualizo las distancias cuando encuentro un camino más corto. Guardo el predecesor de cada edificio para reconstruir el camino final. El resultado muestra la secuencia de edificios y la distancia total en metros.”

### Demostración sugerida

En el grafo de ejemplo del endpoint `/api/rutas/mas-corta`, consulta:

`GET http://localhost:8080/api/rutas/mas-corta?origen=0&destino=3`

Los índices son: 0 Ingeniería, 1 Biblioteca, 2 Cafetería, 3 Rectoría y 4 Laboratorios. Con las conexiones de demostración, la ruta esperada es Ingeniería → Biblioteca → Rectoría, con 220 metros. También puedes probar origen 0 y destino 4.

## 6. Spring Boot y MongoDB (45 segundos)

“Spring Boot inicia la aplicación y publica los controladores REST. Spring Data MongoDB proporciona el repositorio para guardar y consultar estudiantes en una colección. La URI de conexión se configura mediante la variable MONGODB_URI, para no dejar credenciales escritas en el código.”

## 7. Cierre (20 segundos)

“Con este proyecto relaciono las estructuras de datos con un caso universitario. Cada estructura se selecciona por la operación que resuelve: búsqueda, ordenamiento, planificación, recorrido, procesamiento en orden o reversión de acciones. Muchas gracias.”

## Preguntas que puede hacer el profesor

**¿Qué es Dijkstra?**  Es un algoritmo de caminos mínimos para grafos con pesos no negativos. Encuentra la distancia mínima desde un origen a los demás vértices alcanzables.

**¿Por qué la matriz es simétrica?**  Porque el grafo del enunciado es no dirigido: la distancia de A a B es la misma que de B a A.

**¿Qué diferencia hay entre pila y cola?**  Pila: LIFO, último en entrar primero en salir. Cola: FIFO, primero en entrar primero en salir.

**¿Qué pasa si una hora ya está ocupada?**  La matriz detecta el valor reservado y se lanza una excepción de conflicto antes de modificar el bloque.

**¿Por qué MongoDB?**  Porque es una base de datos documental no relacional y cumple el requisito de persistencia no relacional del enunciado.

**¿Qué es polimorfismo en el proyecto?**  Estudiante y Profesor pueden responder al mismo método mostrarInformacion con implementaciones distintas.

**¿Qué limitación tiene Dijkstra?**  No es adecuado para aristas con pesos negativos. Las distancias físicas entre edificios son no negativas, por lo que aplica al caso.

## Lista antes de sustentar

- [ ] Iniciar MongoDB y comprobar conexión.
- [ ] Ejecutar `mvn test` y corregir cualquier fallo.
- [ ] Ejecutar `mvn spring-boot:run`.
- [ ] Probar registro y consulta de estudiante mediante HTTP.
- [ ] Probar ruta 0 a 3 y explicar los 220 metros.
- [ ] Mostrar la matriz de horario y provocar un conflicto.
- [ ] Demostrar en ejecución los módulos de materias, colas, pilas, reportes y CSV cuando estén integrados.
- [ ] Poder explicar cada clase sin leer el guion literalmente.
