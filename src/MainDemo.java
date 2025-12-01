public class MainDemo {
    public static void main(String[] args) {
        Bus<Passenger> bus = new Bus<>(30);
        Taxi<Passenger> taxi = new Taxi<>(4);
        FireTruck fireTruck = new FireTruck(6);
        PoliceCar policeCar = new PoliceCar(4);

        RegularPassenger p1 = new RegularPassenger("Антон");
        RegularPassenger p2 = new RegularPassenger("Олена");
        Firefighter f1 = new Firefighter("Петро");
        Firefighter f2 = new Firefighter("Ігор");
        Policeman c1 = new Policeman("Денис");
        Policeman c2 = new Policeman("Максим");

        bus.boardPassenger(p1);
        bus.boardPassenger(p2);
        bus.boardPassenger(f1);

        taxi.boardPassenger(c1);
        taxi.boardPassenger(f2);

        fireTruck.boardPassenger(f1);
        fireTruck.boardPassenger(f2);

        policeCar.boardPassenger(c1);
        policeCar.boardPassenger(c2);

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);

        System.out.println("Людей на дорозі: " + road.getCountOfHumans());
        System.out.println(bus);
        System.out.println(taxi);
        System.out.println(fireTruck);
        System.out.println(policeCar);
    }
}
