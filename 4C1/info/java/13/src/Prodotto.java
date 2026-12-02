public class Prodotto {
    String nome;
    float prezzo;
    int quantita;

    public Prodotto(String nome, float prezzo, int quantita) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    public void mostraDati() {
        System.out.println(nome + " " + prezzo + " " + quantita);
    }

    public float valoreTotale() {
        return prezzo * quantita;
    }

    public void rifornisci(int quantita) {
        this.quantita += quantita;
    }

    public boolean vendi(int quantita) {
        if (this.quantita - quantita < 0) return false;
        this.quantita -= quantita;
        return true;
    }

    public void applicaSconto(int percentuale) {
        prezzo *= (1 - (percentuale / 100f));
    }

    public boolean isQuantitaMenoDi5() {
        return quantita < 5;
    }

}
