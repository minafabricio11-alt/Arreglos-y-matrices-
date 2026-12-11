package com.universidad.planificacion.controlador;

import com.universidad.planificacion.estructuras.MatrizDistancias;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rutas")
public class RutaController {
    private final String[] edificios = {"Ingenieria", "Biblioteca", "Cafeteria", "Rectoria", "Laboratorios"};
    private final MatrizDistancias grafo = crearGrafo();

    private MatrizDistancias crearGrafo() {
        MatrizDistancias m = new MatrizDistancias(edificios);
        m.agregarConexion(0, 1, 100);
        m.agregarConexion(0, 2, 150);
        m.agregarConexion(1, 3, 120);
        m.agregarConexion(2, 3, 180);
        m.agregarConexion(1, 4, 200);
        m.agregarConexion(3, 4, 90);
        return m;
    }

    @GetMapping("/edificios")
    public String[] edificios() { return edificios.clone(); }

    @GetMapping("/mas-corta")
    public MatrizDistancias.ResultadoRuta rutaMasCorta(
            @RequestParam int origen, @RequestParam int destino) {
        return grafo.dijkstra(origen, destino);
    }
}
