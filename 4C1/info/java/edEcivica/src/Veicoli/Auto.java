package Veicoli;

public class Auto extends Veicolo {
    public Auto(String targa) {
        this(targa, 0);
    }
    public Auto(String targa, float ore) {
        super(targa, 2f, ore);
    }

    @Override
    public float calcolaCO2Risparmiata() {
        return 0;
    }
}
