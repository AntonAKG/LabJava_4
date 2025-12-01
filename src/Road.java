import java.util.ArrayList;
import java.util.List;

public class Road {

    public List<Vehicle<? extends Passenger>> carsInRoad = new ArrayList<>();

    public void addCarToRoad(Vehicle<? extends Passenger> vehicle) {
        carsInRoad.add(vehicle);
    }

    public int getCountOfHumans() {
        int sum = 0;
        for (Vehicle<? extends Passenger> v : carsInRoad) {
            sum += v.getOccupiedSeats();
        }
        return sum;
    }
}
