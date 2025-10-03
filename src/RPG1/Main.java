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
        System.out.println("Gib deinem Spieler einen Namnen!");
        String name = scanner.nextLine();

        Spieler spieler1 = new Spieler(name, klasse);

    }
}
