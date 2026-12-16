package Veicoli;

public abstract class Veicolo {
    String id;
    float costoOrario;
    float ore;

    public Veicolo(String targa, float costoOrario) {
        this(targa, costoOrario, 0);
    }

    public Veicolo(String targa, float costoOrario, float ore) {
        this.id = targa;
        this.costoOrario = costoOrario;
        this.ore = ore;
    }

    public float calcolaCosto() {
        return this.costoOrario * ore;
    }

    public abstract float calcolaCO2Risparmiata();

    public String getTipo() {
        return this.getClass().getSimpleName();
    }

    public String getId() {
        return id;
    }

    public float getCostoOrario() {
        return costoOrario;
    }

    public float getOre() {
        return ore;
    }

    public void setOre(float ore) {
        this.ore = ore;
    }
}