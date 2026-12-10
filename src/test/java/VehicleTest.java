package test.java;

import main.java.Road;
import main.java.exceptions.PassengerNotFoundException;
import main.java.exceptions.VehicleFullException;
import main.java.passengers.Firefighter;
import main.java.passengers.Passenger;
import main.java.passengers.Policeman;
import main.java.vehicles.Bus;
import main.java.vehicles.FireTruck;
import main.java.vehicles.PoliceCar;
import main.java.vehicles.Taxi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {
    private Bus<Passenger> bus;
    private Taxi<Passenger> taxi;
    private FireTruck fireTruck;
    private PoliceCar policeCar;
    private Road road;

    @BeforeEach
    void setUp() {
        bus = new Bus<>(3);
        taxi = new Taxi<>(2);
        fireTruck = new FireTruck(2);
        policeCar = new PoliceCar(2);
        road = new Road();
    }

    @Test
    void boardIncreasesOccupied() {
        bus.board(new Passenger("Іван"));
        assertEquals(1, bus.getOccupied());
        assertEquals(3, bus.getMaxCapacity());
    }

    @Test
    void busAcceptsAllPassengerTypes() {
        bus.board(new Passenger("Іван"));
        bus.board(new Firefighter("Петро"));
        bus.board(new Policeman("Олег"));
        assertEquals(3, bus.getOccupied());
    }

    @Test
    void taxiAcceptsAllPassengerTypes() {
        taxi.board(new Firefighter("Петро"));
        taxi.board(new Policeman("Олег"));
        assertEquals(2, taxi.getOccupied());
    }

    @Test
    void fireTruckAcceptsFirefighters() {
        fireTruck.board(new Firefighter("Петро"));
        fireTruck.board(new Firefighter("Андрій"));
        assertEquals(2, fireTruck.getOccupied());
    }

    @Test
    void policeCarAcceptsPolicemen() {
        policeCar.board(new Policeman("Олег"));
        assertEquals(1, policeCar.getOccupied());
    }

    // fireTruck.board(new Policeman("Олег")) та policeCar.board(new Passenger("Іван"))
    // не компілюються — обмеження забезпечуються generics на етапі компіляції.

    @Test
    void boardToFullVehicleThrows() {
        taxi.board(new Passenger("Іван"));
        taxi.board(new Passenger("Марія"));
        assertThrows(VehicleFullException.class, () -> taxi.board(new Passenger("Ганна")));
        assertEquals(2, taxi.getOccupied());
    }

    @Test
    void disembarkFreesSeat() {
        Passenger ivan = new Passenger("Іван");
        bus.board(ivan);
        bus.disembark(ivan);
        assertEquals(0, bus.getOccupied());
    }

    @Test
    void disembarkMissingPassengerThrows() {
        assertThrows(PassengerNotFoundException.class,
                () -> bus.disembark(new Passenger("Невідомий")));
    }

    @Test
    void disembarkPassengerFromAnotherVehicleThrows() {
        Passenger ivan = new Passenger("Іван");
        bus.board(ivan);
        assertThrows(PassengerNotFoundException.class, () -> taxi.disembark(ivan));
    }

    @Test
    void sameSeatCanBeReusedAfterDisembark() {
        Firefighter petro = new Firefighter("Петро");
        fireTruck.board(petro);
        fireTruck.board(new Firefighter("Андрій"));
        fireTruck.disembark(petro);
        fireTruck.board(new Firefighter("Максим"));
        assertEquals(2, fireTruck.getOccupied());
    }

    @Test
    void boardSamePassengerTwiceThrows() {
        Passenger ivan = new Passenger("Іван");
        bus.board(ivan);
        assertThrows(IllegalArgumentException.class, () -> bus.board(ivan));
    }

    @Test
    void boardNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> bus.board(null));
    }

    @Test
    void zeroCapacityThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Taxi<Passenger>(0));
    }

    @Test
    void boardAllUsesWildcard() {
        List<Firefighter> firefighters = List.of(new Firefighter("F1"), new Firefighter("F2"));
        bus.boardAll(firefighters);
        assertEquals(2, bus.getOccupied());
    }

    @Test
    void boardAllIntoFullVehicleThrows() {
        List<Policeman> policemen = List.of(new Policeman("P1"), new Policeman("P2"), new Policeman("P3"));
        assertThrows(VehicleFullException.class, () -> policeCar.boardAll(policemen));
    }

    @Test
    void roadCountsPeopleInAllVehicles() {
        bus.board(new Passenger("Іван"));
        bus.board(new Policeman("Олег"));
        taxi.board(new Firefighter("Петро"));
        fireTruck.board(new Firefighter("Андрій"));
        fireTruck.board(new Firefighter("Максим"));
        policeCar.board(new Policeman("Богдан"));

        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);

        assertEquals(6, road.getCountOfHumans());
    }

    @Test
    void roadAcceptsVehiclesWithNarrowedPassengerType() {
        Bus<Firefighter> firefighterBus = new Bus<>(5);
        firefighterBus.board(new Firefighter("Петро"));
        road.addCarToRoad(firefighterBus);
        assertEquals(1, road.getCountOfHumans());
    }

    @Test
    void roadCountChangesWhenPassengersLeave() {
        Passenger ivan = new Passenger("Іван");
        bus.board(ivan);
        road.addCarToRoad(bus);
        bus.disembark(ivan);
        assertEquals(0, road.getCountOfHumans());
    }

    @Test
    void emptyRoadHasZeroHumans() {
        assertEquals(0, new Road().getCountOfHumans());
    }
}
