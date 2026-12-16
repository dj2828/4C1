package Veicoli;

public class Monopattino extends Veicolo {
    public Monopattino(String targa) {
        this(targa, 0);
    }
    public Monopattino(String targa, float ore) {
        super(targa, 0.5f, ore);
    }

    @Override
    public float calcolaCO2Risparmiata() {
        return ore * 1.5f;
    }
}
