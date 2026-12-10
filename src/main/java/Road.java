package main.java;

import main.java.passengers.Passenger;
import main.java.vehicles.Vehicle;

import java.util.ArrayList;
import java.util.List;

// Ділянка дороги з транспортними засобами.
public class Road {

    public List<Vehicle<? extends Passenger>> carsInRoad = new ArrayList<>();

    public void addCarToRoad(Vehicle<? extends Passenger> car) {
        carsInRoad.add(car);
    }

    public int getCountOfHumans() {
        int total = 0;
        for (Vehicle<? extends Passenger> car : carsInRoad) {
            total += car.getOccupied();
        }
        return total;
    }
}
