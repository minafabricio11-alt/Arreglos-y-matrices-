def dijkstra(nombres, matriz, origen, destino):
    n = len(nombres)
    if len(matriz) != n or not (0 <= origen < n and 0 <= destino < n):
        raise ValueError("Grafo o índices inválidos.")
    infinito = float("inf")
    dist = [infinito] * n
    previo = [None] * n
    visitado = [False] * n
    dist[origen] = 0

    for _ in range(n):
        candidatos = [i for i in range(n) if not visitado[i]]
        if not candidatos:
            break
        u = min(candidatos, key=lambda i: dist[i])
        if dist[u] == infinito:
            break
        visitado[u] = True
        for v, peso in enumerate(matriz[u]):
            if peso > 0 and not visitado[v] and dist[u] + peso < dist[v]:
                dist[v] = dist[u] + peso
                previo[v] = u

    if dist[destino] == infinito:
        return [], None
    ruta, actual = [], destino
    while actual is not None:
        ruta.append(nombres[actual])
        actual = previo[actual]
    return list(reversed(ruta)), dist[destino]
