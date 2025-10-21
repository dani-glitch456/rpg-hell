package Vererbung;

public abstract class Fahrzeug {


    public abstract void fahren(int distanze);


    private Person besitzer;
    private Person fahrer;

    public void setFahrer(Person fahrer) {
        this.fahrer = fahrer;
    }

    public void setBesitzer(Person besitzer) {
        this.besitzer = besitzer;
    }

    @Override
    public String toString() {
        return "Fahrzeug{" +
                "besitzer=" + besitzer +
                ", fahrer=" + fahrer +
                '}';
    }

    public Person getFahrer() {
        return fahrer;
    }

    public Person getBesitzer() {
        return besitzer;
    }
}

