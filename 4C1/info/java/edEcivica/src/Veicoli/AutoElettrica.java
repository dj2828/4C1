package Veicoli;

public class AutoElettrica extends Veicolo {
    public AutoElettrica(String targa) {
        this(targa, 0);
    }
    public AutoElettrica(String targa, float ore) {
        super(targa, 1.5f, ore);
    }

    @Override
    public float calcolaCO2Risparmiata() {
        return ore * 0.3f;
    }
}
