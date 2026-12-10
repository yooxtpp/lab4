package main.java.vehicles;

import main.java.exceptions.PassengerNotFoundException;
import main.java.exceptions.VehicleFullException;
import main.java.passengers.Passenger;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public abstract class Vehicle<T extends Passenger> {
    private final int maxCapacity;
    private final List<T> passengers = new ArrayList<>();

    protected Vehicle(int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Кількість місць має бути більшою за 0");
        }
        this.maxCapacity = maxCapacity;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getOccupied() {
        return passengers.size();
    }

    public void board(T passenger) {
        if (passenger == null) {
            throw new IllegalArgumentException("Пасажир не може бути null");
        }
        if (passengers.contains(passenger)) {
            throw new IllegalArgumentException("Пасажир " + passenger + " вже сидить у транспортному засобі");
        }
        if (passengers.size() >= maxCapacity) {
            throw new VehicleFullException(
                    "Усі місця зайняті (" + maxCapacity + "), не вдалося посадити " + passenger);
        }
        passengers.add(passenger);
    }

    public void disembark(T passenger) {
        if (!passengers.remove(passenger)) {
            throw new PassengerNotFoundException(
                    "Пасажира " + passenger + " немає у транспортному засобі");
        }
    }

    public void boardAll(Collection<? extends T> source) {
        for (T passenger : source) {
            board(passenger);
        }
    }

    public List<T> getPassengers() {
        return Collections.unmodifiableList(passengers);
    }
}
