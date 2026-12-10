package main.java.vehicles;

import main.java.passengers.Passenger;

public class Taxi<T extends Passenger> extends Vehicle<T> {
    public Taxi(int maxCapacity) {
        super(maxCapacity);
    }
}
