public class Prenotazione {
    Cliente cliente;
    int numeroNotti;
    float prezzoNotte;

    public Prenotazione(Cliente cliente, int numeroNotti, float prezzoNotte) {
        this.cliente = cliente;
        this.numeroNotti = numeroNotti;
        this.prezzoNotte = prezzoNotte;
    }

    public void  mostraPrenotazione() {
        cliente.mostraDati();
        System.out.println("Numero notti: " + numeroNotti + ", Prezzo per notte: " + prezzoNotte);
    }

    public float calcolaTotale() {
        return numeroNotti * prezzoNotte;
    }

    public void aggiungiNotti(int notti) {
        numeroNotti += notti;
    }

    public boolean isMoreThan1Week() {
        return numeroNotti > 7;
    }
}
