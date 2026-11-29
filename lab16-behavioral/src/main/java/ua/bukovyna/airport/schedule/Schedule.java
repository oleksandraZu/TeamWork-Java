package ua.bukovyna.airport.schedule;

import java.time.LocalTime;
import java.util.*;

/** Originator: розклад. Внутрішній стан закритий; знімок створює і читає лише сам розклад. */
public final class Schedule {
    private final Map<String, Flight> flights = new LinkedHashMap<>();

    public void add(Flight flight) {
        flights.put(flight.number(), flight);
    }

    public void reschedule(String number, LocalTime departure) {
        Flight f = require(number);
        flights.put(number, new Flight(number, f.destination(), f.gate(), f.runway(), departure));
    }

    public void changeGate(String number, String gate) {
        Flight f = require(number);
        flights.put(number, new Flight(number, f.destination(), gate, f.runway(), f.departure()));
    }

    public void changeRunway(String number, String runway) {
        Flight f = require(number);
        flights.put(number, new Flight(number, f.destination(), f.gate(), runway, f.departure()));
    }

    public void remove(String number) {
        require(number);
        flights.remove(number);
    }

    public List<String> lines() {
        List<String> result = new ArrayList<>();
        for (Flight f : flights.values()) {
            result.add(f.toString());
        }
        return result;
    }

    /** Створює знімок поточного стану. */
    public Snapshot save() {
        return new Snapshot(flights);
    }

    /** Відновлює стан зі знімка. */
    public void restore(Snapshot snapshot) {
        flights.clear();
        flights.putAll(snapshot.state);
    }

    private Flight require(String number) {
        Flight f = flights.get(number);
        if (f == null) {
            throw new IllegalArgumentException("Рейс не знайдено: " + number);
        }
        return f;
    }

    /**
     * Memento: непрозорий для інших класів — без публічних полів і методів доступу.
     * Вміст незмінний і доступний лише Schedule (приватне поле вкладеного класу).
     */
    public static final class Snapshot {
        private final Map<String, Flight> state;

        private Snapshot(Map<String, Flight> source) {
            this.state = Collections.unmodifiableMap(new LinkedHashMap<>(source));
        }
    }
}
