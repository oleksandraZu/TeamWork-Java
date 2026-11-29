package ua.bukovyna.airport.schedule;

import java.time.LocalTime;

/** Незмінний запис про рейс (безпечно копіюється у знімок). */
public record Flight(String number, String destination, String gate, String runway, LocalTime departure) {
    @Override
    public String toString() {
        return String.format("%s -> %-8s вихід %-3s смуга %s вильот %s", number, destination, gate, runway, departure);
    }
}
