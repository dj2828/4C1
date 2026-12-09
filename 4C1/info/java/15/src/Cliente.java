public class Cliente {
    String nome;
    String cognome;
    int eta;

    public Cliente(String nome, String cognome, int eta) {
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
    }

    public void mostraDati() {
        System.out.println("Nome: " + nome + ", Cognome: " + cognome + ", Età: " + eta);
    }


}
