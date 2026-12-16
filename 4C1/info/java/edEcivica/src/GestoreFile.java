import Veicoli.*;

import java.io.*;
import java.util.ArrayList;

public class GestoreFile {

    public static void salvaTutto(ArrayList<Utente> listaUtenti) throws IOException {
        try (PrintWriter write = new PrintWriter(new FileWriter("storico.txt"))) {
            for (Utente u : listaUtenti) {
                write.println("_" + u.getNome());

                for (Veicolo v : u.getStorico()) {
                    write.println(v.getTipo() + ";" + v.getId() + ";" + v.getOre());
                }
            }
        }
    }

    public static ArrayList<Utente> leggiFile() throws IOException {
        ArrayList<Utente> listaUtenti = new ArrayList<>();
        File file = new File("storico.txt");
        if (!file.exists()) return listaUtenti;

        try (BufferedReader lettura = new BufferedReader(new FileReader(file))) {
            String riga;
            Utente userCorrente = null;

            while ((riga = lettura.readLine()) != null) {
                riga = riga.trim();
                if (riga.isEmpty()) continue;

                if (riga.startsWith("_")) {
                    if (userCorrente != null) {
                        listaUtenti.add(userCorrente);
                    }
                    userCorrente = new Utente(riga.substring(1));

                } else if (userCorrente != null) {
                    String[] dati = riga.split(";");
                    String tipo = dati[0];
                    String id = dati[1];
                    float ore = Float.parseFloat(dati[2]);

                    Veicolo v = switch (tipo) {
                        case "Veicoli.Bici" -> new Bici(id, ore);
                        case "Veicoli.Monopattino" -> new Monopattino(id, ore);
                        case "Veicoli.Auto" -> new Auto(id, ore);
                        case "Veicoli.AutoElettrica" -> new AutoElettrica(id, ore);
                        default -> null;
                    };

                    if (v != null) {
                        userCorrente.prendiVeicolo(v);
                    }
                }
            }

            if (userCorrente != null) {
                listaUtenti.add(userCorrente);
            }
        }

        return listaUtenti;
    }
}