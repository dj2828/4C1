def analizza_torneo(punteggi: dict, soglia=50):
    qualificati = []
    record = 0
    campioni = []

    for nome, punteggio in punteggi.items():
        if punteggio > record:
            campioni.clear()
            record = punteggio
            campioni.append(nome)
        elif punteggio == record:
            campioni.append(nome)

        if punteggio >= soglia:
            qualificati.append(nome)

    return qualificati, record, campioni

punteggi = {
    "Robin": 88,
    "Marian": 94,
    "Little John": 45,
    "Fra Tuck": 50,
    "Will Scarlet": 94,
    "Sceriffo": 31
}
soglia = 50
qualificati, record, campioni = analizza_torneo(punteggi, soglia)

print(f"Punteggio soglia: {soglia}")
print(f"Punteggio massimo: {record}")
print(f"Arcieri qualificati: {', '.join(qualificati)}")
print(f"Campioni di Sherwood: {', '.join(campioni)}")