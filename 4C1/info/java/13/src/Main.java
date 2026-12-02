import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Nome: ");
        String nome = input.readLine();
        System.out.print("Prezzo: ");
        float prezzo = Float.parseFloat(input.readLine());
        System.out.print("Quantità: ");
        int quantita = Integer.parseInt(input.readLine());

        Prodotto prodotto = new Prodotto(nome, prezzo, quantita);

        while(true) {
            System.out.print("""
                \n1) View
                2) Tot
                3) Rifornisci
                4) Vendi
                5) Sconto
                6) Is <5
                7) Exit
                ?\s""");
            int scelta = Integer.parseInt(input.readLine());

            if (scelta == 1) {
                prodotto.mostraDati();
            } else if (scelta == 2) {
                System.out.println("Totale: " + prodotto.valoreTotale());
            } else if (scelta == 3) {
                System.out.print("Quantità? ");
                quantita = Integer.parseInt(input.readLine());
                prodotto.rifornisci(quantita);
            } else if (scelta == 4) {
                System.out.print("Quantità? ");
                quantita = Integer.parseInt(input.readLine());
                if (prodotto.vendi(quantita)) System.out.println("Ok");
                else System.out.println("Stock non sufficiente");
            } else if (scelta == 5) {
                prodotto.applicaSconto(20);
            } else if (scelta == 6) {
                if (prodotto.isQuantitaMenoDi5()) System.out.println("Meno di 5");
                else System.out.println("Piu di 5");
            } else if (scelta == 7) break;
        }
    }
}
