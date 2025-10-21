package Vererbung;

public class PKW extends Fahrzeug{

    @Override
    public void fahren(int distanze) {


        if (getFahrer() != null) {
            System.out.println(getFahrer().getName() +" fährt "+distanze+"km mit dem PKW.");
        } else{
            System.out.println("Kein Fahrer: PKW kann nicht gestartet werden.");
        }
    }
    @Override
    public String toString() {
        return super.toString()+ "PKW{}";
    }
}
