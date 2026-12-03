import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Targa: ");
        String targa = input.readLine();
        System.out.print("Ore di sosta: ");
        int ore_di_sosta = Integer.parseInt(input.readLine());
        System.out.print("Tariffa oraria: ");
        float tariffa_oraria = Float.parseFloat(input.readLine());
        AutoParcheggiata auto = new AutoParcheggiata(targa, ore_di_sosta, tariffa_oraria);

        while (true) {
            System.out.print("""
                \n1) Print
                2) Add ore di sosta
                3) Totale
                4) Supera le 8 ore?
                5) Edit tariffa oraria
                6) Tot scontato
                7) Exit
                ?\s""");
            int scelta = Integer.parseInt(input.readLine());

            if (scelta == 1) {
                auto.print();
            } else if (scelta == 2) {
                System.out.print("? ");
                auto.addOreSosta(Integer.parseInt(input.readLine()));
            } else if (scelta == 3) {
                System.out.println("Totale: " + auto.calcoloTotale() + "€");
            } else if (scelta == 4) {
                if (auto.isSostaPiu8Ore())
                    System.out.println("Sì");
                else
                    System.out.println("No");
            } else if (scelta == 5) {
                System.out.print("? ");
                auto.setTariffa_oraria(Float.parseFloat(input.readLine()));
            } else if (scelta == 6) {
                System.out.print("Sconto (%)? ");
                int perc = Integer.parseInt(input.readLine());
                System.out.println(auto.calcoloTotale() * (1 - perc / 100f) + "€");
            } else if (scelta == 7) {
                break;
            }
        }
    }
}
