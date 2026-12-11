# Implementaciones complementarias solicitadas en Python.
# El backend oficial mantiene también los arreglos nativos exigidos en Java.

class RegistroNotas:
    def __init__(self):
        self.notas = [[None for _ in range(20)] for _ in range(10)]

    def registrar(self, semestre, materia, nota):
        if not 0 <= semestre < 10 or not 0 <= materia < 20:
            raise IndexError("Semestre o posición de materia fuera de rango.")
        if not 0.0 <= nota <= 5.0:
            raise ValueError("La nota debe estar entre 0.0 y 5.0.")
        self.notas[semestre][materia] = float(nota)

    def promedio_semestre(self, semestre):
        if not 0 <= semestre < 10:
            raise IndexError("Semestre fuera de rango.")
        valores = [n for n in self.notas[semestre] if n is not None]
        return sum(valores) / len(valores) if valores else 0.0

    def promedio_acumulado(self):
        valores = [n for fila in self.notas for n in fila if n is not None]
        return sum(valores) / len(valores) if valores else 0.0
