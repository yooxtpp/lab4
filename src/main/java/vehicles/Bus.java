package main.java.vehicles;

import main.java.passengers.Passenger;

public class Bus<T extends Passenger> extends Vehicle<T> {
    public Bus(int maxCapacity) {
        super(maxCapacity);
    }
}
