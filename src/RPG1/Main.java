package RPG1;

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] options = {"Barbar", "Daemonenjaeger", "Moench", "Hexendoktor", "Zauberer"};
        System.out.println(Arrays.toString(options));
        System.out.println("Wähle eine der Klassen!");
        String klasse = scanner.nextLine();
        System.out.println("Gib deinem Spieler einen Namen!");
        String name = scanner.nextLine();

        Spieler spieler = new Spieler(name, klasse);

        // Beispiel-Testausgaben
        spieler.zeichnen();

        System.out.println("\n--- Levelaufstieg-Test ---");
        // Spieler steigt ein Level auf, mit Fokus auf Angriff und Präzision
        spieler.levelAnstieg(true, true, false, false, false);
        spieler.zeichnen();

        scanner.close();
    }
}
