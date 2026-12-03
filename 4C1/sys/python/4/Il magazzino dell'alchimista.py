class Magazzino:
    inventario = {}

    def __init__(self, items: dict):
        self.inventario = items

    def aggiorna_inventario(self, carico: list[str]):
        for i in carico:
            key, quantita = i.split(":")
            if key not in self.inventario:
                self.inventario[key] = 0
            self.inventario[key] += int(quantita)

    def stampa_inventario(self, titolo):
        print(f"=== {titolo} ===")
        for key, value in self.inventario.items():
            print(f"- {key}: {value}")

magazzino = Magazzino({
    "polvere di stelle": 12,
    "radice di mandragola": 5,
    "scaglie di drago": 2
})
carico = [
    "radice di mandragola:4",
    "bava di rospo:10",
    "polvere di stelle:8",
    "bava di rospo:5"
]

magazzino.stampa_inventario("Inventario iniziale")
print()
magazzino.aggiorna_inventario(carico)
magazzino.stampa_inventario("Inventario finale")