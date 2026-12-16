package Veicoli;

public class Bici extends Veicolo {
    public Bici(String targa) {
        this(targa, 0);
    }
    public Bici(String targa, float ore) {
        super(targa, 0.2f, ore);
    }

    @Override
    public float calcolaCO2Risparmiata() {
        return ore * 1.8f; // Esempio: 1.8 kg di CO2 risparmiata all'ora rispetto all'auto
    }
}