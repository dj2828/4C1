import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

    static int askIndice(Prenotazione[] prenotazioni) throws IOException {
        System.out.print("Nome? ");
        String nome = input.readLine();
        for (int i = 0; i < prenotazioni.length; i++) {
            if (nome.equalsIgnoreCase(prenotazioni[i].cliente.nome))
                return i;
        }
        return 0;
    }
    static void main(String[] args) throws IOException {
        System.out.print("Numero di clienti? ");
        int n = Integer.parseInt(input.readLine());

        Prenotazione[] prenotazioni = new Prenotazione[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nome: ");
            String nome = input.readLine();
            System.out.print("Cognome: ");
            String cognome = input.readLine();
            System.out.print("Età: ");
            int eta = Integer.parseInt(input.readLine());

            System.out.print("Numero notti: ");
            int numeroNotti = Integer.parseInt(input.readLine());
            System.out.print("Prezzo per notte: ");
            float prezzoPerNotte = Float.parseFloat(input.readLine());

            prenotazioni[i] = new Prenotazione(new Cliente(nome, cognome, eta), numeroNotti, prezzoPerNotte);
        }

        while(true) {
            System.out.print("""
                \n1) Sout
                2) Totale
                3) add notti
                4) is more than settimana
                5) Exit
                ?\s""");
            int scelta = Integer.parseInt(input.readLine());
            if (scelta == 1) {
                prenotazioni[askIndice(prenotazioni)].mostraPrenotazione();
            } else if (scelta == 2) {
                System.out.println(prenotazioni[askIndice(prenotazioni)].calcolaTotale());
            } else if (scelta == 3) {
                System.out.print("? ");
                prenotazioni[askIndice(prenotazioni)].aggiungiNotti(Integer.parseInt(input.readLine()));
            } else if (scelta == 4) {
                if (prenotazioni[askIndice(prenotazioni)].isMoreThan1Week())
                    System.out.println("Sì");
                else
                    System.out.println("No");
            } else if (scelta == 5) {
                break;
            }
        }
    }
}
