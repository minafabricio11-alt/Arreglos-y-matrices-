import unittest
from matrices import MatrizHorario
from arreglos import RegistroNotas
from dijkstra import dijkstra

class PruebasProyecto(unittest.TestCase):
    def test_reserva_horario(self):
        m = MatrizHorario()
        m.reservar(1, 8, 2)
        self.assertFalse(m.disponible(1, 9))

    def test_promedio(self):
        r = RegistroNotas()
        r.registrar(0, 0, 4.0)
        r.registrar(0, 1, 3.0)
        self.assertEqual(r.promedio_semestre(0), 3.5)

    def test_dijkstra(self):
        nombres = ['A', 'B', 'C', 'D', 'E']
        matriz = [[0]*5 for _ in range(5)]
        for a,b,w in [(0,1,100),(1,3,120),(0,2,150),(2,3,180)]:
            matriz[a][b] = matriz[b][a] = w
        ruta, distancia = dijkstra(nombres, matriz, 0, 3)
        self.assertEqual(ruta, ['A', 'B', 'D'])
        self.assertEqual(distancia, 220)

if __name__ == '__main__':
    unittest.main()
