package RPG1;

public class Spieler {

    // === Attribute ===
    private String name;
    private String klasse;
    private int level;

    private int angriff;
    private int verteidigung;
    private int willenskraft;
    private int praezision;
    private int vitalitaet;

    private double lebensenergie;
    private double zauberenergie;
    private double maxLebensenergie;
    private double maxZauberenergie;

    // === Konstruktor ===
    public Spieler(String name, String klasse) {
        this.name = name;
        this.level = 1;
        this.maxLebensenergie = 10;
        this.maxZauberenergie = 10;
        this.lebensenergie = maxLebensenergie;
        this.zauberenergie = maxZauberenergie;

        switch (klasse) {
            case "Barbar" -> {
                this.klasse = "Barbar";
                setEigenschaften(5, 3, 4, 2, 1);
            }
            case "Daemonenjaeger" -> {
                this.klasse = "Daemonenjaeger";
                setEigenschaften(4, 3, 2, 2, 5);
            }
            case "Moench" -> {
                this.klasse = "Moench";
                setEigenschaften(3, 4, 3, 5, 5);
            }
            case "Hexendoktor" -> {
                this.klasse = "Hexendoktor";
                setEigenschaften(5, 3, 2, 1, 5);
            }
            case "Zauberer" -> {
                this.klasse = "Zauberer";
                setEigenschaften(4, 4, 2, 2, 5);
            }
            default -> {
                System.out.println("Fehler: Ungültige Klasse!");
                System.exit(1);
            }
        }
    }

    // === Hilfsmethode zur Initialisierung der Eigenschaften ===
    private void setEigenschaften(int angriff, int praezision, int vitalitaet, int verteidigung, int willenskraft) {
        this.angriff = angriff;
        this.praezision = praezision;
        this.vitalitaet = vitalitaet;
        this.verteidigung = verteidigung;
        this.willenskraft = willenskraft;
    }

    // === Levelaufstieg-Logik ===
    public void levelUp(boolean ang, boolean pra, boolean vit, boolean vert, boolean will) {
        int gewaehlteAttribute = 0;
        if (ang) gewaehlteAttribute++;
        if (pra) gewaehlteAttribute++;
        if (vit) gewaehlteAttribute++;
        if (vert) gewaehlteAttribute++;
        if (will) gewaehlteAttribute++;

        if (gewaehlteAttribute == 0) {
            System.out.println("Keine Eigenschaft gewählt – kein Levelaufstieg möglich!");
            return;
        }

        if (gewaehlteAttribute > 2) {
            System.out.println("Zu viele Eigenschaften gewählt! Maximal 2 erlaubt.");
            return;
        }

        if (level >= 40) {
            System.out.println("Maximales Level erreicht!");
            return;
        }

        level++;

        // Attributsteigerung
        int steigerung = (gewaehlteAttribute == 1) ? 2 : 1;
        if (ang) angriff += steigerung;
        if (pra) praezision += steigerung;
        if (vit) vitalitaet += steigerung;
        if (vert) verteidigung += steigerung;
        if (will) willenskraft += steigerung;

        // Lebens- & Zauberenergie aktualisieren
        maxLebensenergie *= 1.05;
        maxZauberenergie *= 1.05;
        lebensenergie = maxLebensenergie;
        zauberenergie = maxZauberenergie;

        System.out.println("\n>>> Levelaufstieg! " + name + " ist jetzt Level " + level + ".");
    }

    // === Getter ===
    public String getName() { return name; }
    public String getKlasse() { return klasse; }
    public int getLevel() { return level; }
    public int getAngriff() { return angriff; }
    public int getVerteidigung() { return verteidigung; }
    public int getWillenskraft() { return willenskraft; }
    public int getPraezision() { return praezision; }
    public int getVitalitaet() { return vitalitaet; }
    public double getLebensenergie() { return lebensenergie; }
    public double getZauberenergie() { return zauberenergie; }
    public double getMaxLebensenergie() { return maxLebensenergie; }
    public double getMaxZauberenergie() { return maxZauberenergie; }

    public void anzeigen() {
        System.out.println("\n======================================");
        System.out.println("         SPIELERINFORMATIONEN         ");
        System.out.println("======================================");
        System.out.println("Name: " + name);
        System.out.println("Klasse: " + klasse);
        System.out.println("Level: " + level);
        System.out.println("--------------------------------------");
        System.out.println("Angriff:      " + angriff);
        System.out.println("Präzision:    " + praezision);
        System.out.println("Vitalität:    " + vitalitaet);
        System.out.println("Verteidigung: " + verteidigung);
        System.out.println("Willenskraft: " + willenskraft);
        System.out.println("--------------------------------------");
        System.out.printf("Lebensenergie: %.1f / %.1f%n", lebensenergie, maxLebensenergie);
        System.out.printf("Zauberenergie: %.1f / %.1f%n", zauberenergie, maxZauberenergie);
        System.out.println("--------------------------------------");
        System.out.println(getAsciiArt());
        System.out.println("======================================\n");
    }

    // === ASCII-Art je nach Klasse ===
    private String getAsciiArt() {
        return switch (klasse) {
            case "Barbar" -> "  O\n /|>===>\n / \\    (Axt)";
            case "Daemonenjaeger" -> "  O\n /|\\   (Armbrust)\n / \\";
            case "Moench" -> "  O\n ( )   (Gebetshaltung)\n / \\";
            case "Hexendoktor" -> "  O\n /|\\   (Stab)\n / \\";
            case "Zauberer" -> "  O\n /|\\✨ (Zauberstab)\n / \\";
            default -> "Unbekannte Klasse.";
        };
    }
}
