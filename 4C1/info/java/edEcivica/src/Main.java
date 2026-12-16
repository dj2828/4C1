import Veicoli.Auto;
import Veicoli.Bici;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    static void main(String[] args) throws IOException {
        ArrayList<Utente> u = new ArrayList<>();

        u.add(new Utente("a"));
        u.get(0).prendiVeicolo(new Auto("iegi"));

        u.add(new Utente("b"));
        u.get(1).prendiVeicolo(new Bici("aswegi", 3.4f));

        GestoreFile.salvaTutto(u);

        ArrayList<Utente> a = GestoreFile.leggiFile();

        for (Utente user: a) {
            user.print();
        }
    }
}