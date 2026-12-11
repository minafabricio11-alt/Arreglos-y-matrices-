class MatrizHorario:
    DIAS = 7
    HORAS = 24

    def __init__(self):
        self.reservas = [[False] * self.HORAS for _ in range(self.DIAS)]

    def reservar(self, dia, hora, duracion):
        self._validar(dia, hora, duracion)
        if any(self.reservas[dia][h] for h in range(hora, hora + duracion)):
            raise ValueError("Horario conflictivo.")
        for h in range(hora, hora + duracion):
            self.reservas[dia][h] = True

    def liberar(self, dia, hora, duracion):
        self._validar(dia, hora, duracion)
        for h in range(hora, hora + duracion):
            self.reservas[dia][h] = False

    def disponible(self, dia, hora):
        self._validar(dia, hora, 1)
        return not self.reservas[dia][hora]

    @staticmethod
    def _validar(dia, hora, duracion):
        if not 0 <= dia < 7 or not 0 <= hora < 24 or duracion < 1 or hora + duracion > 24:
            raise ValueError("Día, hora o duración fuera de rango.")
