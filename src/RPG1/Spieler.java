package RPG1;

/**
 * Die Klasse Spieler repräsentiert einen Charakter im RPG-Spiel "HELL".
 * Sie enthält alle relevanten Eigenschaften eines Spielers, inklusive Methoden
 * zum Levelaufstieg und zur Anzeige der Charakterwerte.
 */
public class Spieler {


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


    public Spieler(String name, String klasse) {
        this.name = name;
        this.level = 1;
        this.maxLebensenergie = 10;
        this.maxZauberenergie = 10;
        this.lebensenergie = maxLebensenergie;
        this.zauberenergie = maxZauberenergie;


        if (klasse.equals("Barbar")) {
            this.klasse = "Barbar";
            setEigenschaften(5, 3, 4, 2, 1);
        } else if (klasse.equals("Daemonenjaeger")) {
            this.klasse = "Daemonenjaeger";
            setEigenschaften(4, 3, 2, 2, 5);
        } else if (klasse.equals("Moench")) {
            this.klasse = "Moench";
            setEigenschaften(3, 4, 3, 5, 5);
        } else if (klasse.equals("Hexendoktor")) {
            this.klasse = "Hexendoktor";
            setEigenschaften(5, 3, 2, 1, 5);
        } else if (klasse.equals("Zauberer")) {
            this.klasse = "Zauberer";
            setEigenschaften(4, 4, 2, 2, 5);
        } else {
            System.out.println("Fehler: Ungültige Klasse!");
            System.exit(1);
        }
    }


    private void setEigenschaften(int angriff, int praezision, int vitalitaet, int verteidigung, int willenskraft) {
        this.angriff = angriff;
        this.praezision = praezision;
        this.vitalitaet = vitalitaet;
        this.verteidigung = verteidigung;
        this.willenskraft = willenskraft;
    }


    public void levelAnstieg(boolean ang, boolean pra, boolean vit, boolean vert, boolean will) {
        int count = 0;
        if (ang) count++;
        if (pra) count++;
        if (vit) count++;
        if (vert) count++;
        if (will) count++;

        if (count == 0) {
            System.out.println("Keine Eigenschaft gewählt – kein Levelaufstieg möglich!");
            return;
        }

        if (count > 2) {
            System.out.println("Zu viele Eigenschaften gewählt! Maximal 2 erlaubt.");
            return;
        }


        if (level < 40) {
            level++;
        } else {
            System.out.println("Maximales Level erreicht!");
            return;
        }


        if (count == 1) {
            if (ang) angriff += 2;
            if (pra) praezision += 2;
            if (vit) vitalitaet += 2;
            if (vert) verteidigung += 2;
            if (will) willenskraft += 2;
        } else {
            if (ang) angriff++;
            if (pra) praezision++;
            if (vit) vitalitaet++;
            if (vert) verteidigung++;
            if (will) willenskraft++;
        }


        maxLebensenergie *= 1.05;
        maxZauberenergie *= 1.05;
        lebensenergie = maxLebensenergie;
        zauberenergie = maxZauberenergie;

        System.out.println("\n>>> Levelaufstieg! " + name + " ist jetzt Level " + level + ".");
    }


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


    public void zeichnen() {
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


    private String getAsciiArt() {
        switch (klasse) {
            case "Barbar":
                return "  O\n /|>===>\n / \\    (Axt)";
            case "Daemonenjaeger":
                return "  O\n /|\\   (Armbrust)\n / \\";
            case "Moench":
                return "  O\n ( )   (Gebetshaltung)\n / \\";
            case "Hexendoktor":
                return "  O\n /|\\   (Stab)\n / \\";
            case "Zauberer":
                return "  O\n /|\\✨ (Zauberstab)\n / \\";
            default:
                return "Unbekannte Klasse.";
        }
    }
}
