package RPG1;

import java.util.Scanner;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Verfügbare Klassen
        String[] klassenOptionen = {"Barbar", "Daemonenjaeger", "Moench", "Hexendoktor", "Zauberer"};
        System.out.println("Verfügbare Klassen: " + Arrays.toString(klassenOptionen));

        // Klassenauswahl
        System.out.print("Wähle eine Klasse: ");
        String ausgewaehlteKlasse = input.nextLine().trim();

        // Namenseingabe
        System.out.print("Gib deinem Spieler einen Namen: ");
        String spielerName = input.nextLine().trim();

        // Spieler erstellen
        Spieler spieler = new Spieler(spielerName, ausgewaehlteKlasse);

        // Startinformationen anzeigen
        spieler.anzeigen();

        // Test: Levelaufstieg
        System.out.println("\n--- Levelaufstieg-Test ---");
        System.out.println("Fokus: Angriff & Präzision");
        spieler.levelUp(true, true, false, false, false);
        spieler.anzeigen();

        input.close();
    }
}
