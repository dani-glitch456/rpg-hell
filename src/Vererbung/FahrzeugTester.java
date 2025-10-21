package Vererbung;

public class FahrzeugTester {
    public static void main(String[] args) {
        Fahrzeug f1 = new PKW();
        f1.fahren(5);


    Person p1 = new Person("Daniel");
    Person p2= new Person("Mama");


    f1.setBesitzer(p2);
    f1.setFahrer(p1);
    System.out.println(f1);
    f1.fahren(5);

    }
}

