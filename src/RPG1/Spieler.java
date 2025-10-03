package RPG1;

public class Spieler {
    private String name;
    private String klasse;
    private int level;
    private int angriff;
    private int verteidigung;
    private int willenskraft;
    private int praezision;
    private int vitalitaet;


    public Spieler(String name, String klasse) {
        if (klasse.equals("Barbar")) {
            this.klasse = "Barbar";
            setEigenschaften(5,3,4,2,1);
        }
        else if(klasse.equals("Daemonenjaeger")){
            this.klasse = "Daemonenjaeger";
            setEigenschaften(4,3,2,2,5);
        }
        else if(klasse.equals("Moench")){
            this.klasse = "Moench";
            setEigenschaften(3,4,3,5,5);
        }
        else if(klasse.equals("Hexendoktor")){
            this.klasse = "Hexendoktor";
            setEigenschaften( 5,3,2,1,5);
        }
        else if(klasse.equals("Zauberer")){
            this.klasse = "Zauberer";
            setEigenschaften(4,4,2,2,5);
        }
        else{
            System.out.println("Fehler");
            System.exit(1);
        }
    }

    private void setEigenschaften(int angriff, int praezision, int vitalitaet, int verteidigung, int willenskraft){
        this.angriff = angriff;
        this.praezision = praezision;
        this.vitalitaet = vitalitaet;
        this.verteidigung = verteidigung;
        this.willenskraft = willenskraft;
    }
}