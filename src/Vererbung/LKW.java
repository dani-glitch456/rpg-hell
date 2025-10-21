package Vererbung;

public class LKW extends Fahrzeug{

    @Override
    public void fahren(int distanze){
        System.out.println("LKW fährt "+ distanze);
    }

    @Override
    public String toString() {
        return "LKW{}";
    }
}
