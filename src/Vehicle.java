import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Vehicle<T extends Passenger> {
    private final int capacity;
    private final List<T> passengers = new ArrayList<>();

    protected Vehicle(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be > 0");
        }
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    public List<T> getPassengers() {
        return Collections.unmodifiableList(passengers);
    }

    public void boardPassenger(T passenger) {
        if (getOccupiedSeats() >= capacity) {
            throw new NoSeatsAvailableException(
                    "No free seats in " + getClass().getSimpleName()
            );
        }
        passengers.add(passenger);
    }

    public void disembarkPassenger(T passenger) {
        boolean removed = passengers.remove(passenger);
        if (!removed) {
            throw new PassengerNotFoundException(
                    "Passenger " + passenger + " is not in " + getClass().getSimpleName()
            );
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                "{capacity=" + capacity +
                ", occupied=" + getOccupiedSeats() +
                ", passengers=" + passengers +
                '}';
    }
}
