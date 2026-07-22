import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Car c1 = new Car("gasolina", 25);
        Car c2 = new Car("alcool", 60);
        //Building b1 = new Building(150, true, 600, true);
        //Building b2 = new Building(15, false, 100, false);
        Bicycle m1 = new Bicycle("Chevrolet", 15);
        Bicycle m2 = new Bicycle("Hyundai", 20);

        Building b1 = new House(150, true, 600, true);
        Building b2 = new School(168, false, 120, false);

        ArrayList<CarbonFootprint> lista = new ArrayList<CarbonFootprint>();
        lista.add(c1);
        lista.add(c2);
        lista.add(b1);
        lista.add(b2);
        lista.add(m1);
        lista.add(m2);

        for(CarbonFootprint a:lista){
            System.out.println(a.getCarbonFootprint());
        }

    }
}