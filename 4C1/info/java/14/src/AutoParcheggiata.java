public class AutoParcheggiata {
    String targa;
    int ore_di_sosta;
    float tariffa_oraria;

    public AutoParcheggiata(String targa, int ore_di_sosta, float tariffa_oraria) {
        this.targa = targa;
        this.ore_di_sosta = ore_di_sosta;
        this.tariffa_oraria = tariffa_oraria;
    }

    public void print() {
        System.out.println(targa + ", " + ore_di_sosta + ", " + tariffa_oraria);
    }

    public void addOreSosta(int ore) {
        ore_di_sosta += ore;
    }

    public float calcoloTotale() {
        return ore_di_sosta*tariffa_oraria;
    }

    public boolean isSostaPiu8Ore() {
        return ore_di_sosta > 8;
    }

    public void setTariffa_oraria(float tariffa_oraria) {
        this.tariffa_oraria = tariffa_oraria;
    }
}
