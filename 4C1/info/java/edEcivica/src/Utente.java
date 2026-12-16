import Veicoli.Veicolo;

import java.util.ArrayList;

public class Utente {
    private final String nome;
    private final ArrayList<Veicolo> storico;

    public Utente(String nome) {
        this.nome = nome;
        this.storico = new ArrayList<>(); // Fondamentale inizializzarla!
    }

    public void prendiVeicolo(Veicolo veicolo) {
        this.storico.add(veicolo);
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Veicolo> getStorico() {
        return storico;
    }

    public void print() {
        System.out.println(nome + ":");
        for (Veicolo v: storico) {
            System.out.println("\t" + v.getTipo() + " " + v.getId() + " " + v.getCostoOrario());
        }
    }
}