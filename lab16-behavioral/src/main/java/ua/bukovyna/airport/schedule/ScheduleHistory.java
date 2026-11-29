package ua.bukovyna.airport.schedule;

import ua.bukovyna.airport.Log;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/** Caretaker: зберігає іменовані варіанти розкладу, але не бачить і не змінює їхній вміст. */
public final class ScheduleHistory {
    private static final String SRC = "ScheduleHistory";
    private final Map<String, Schedule.Snapshot> snapshots = new LinkedHashMap<>();

    public void save(String name, Schedule schedule) {
        snapshots.put(name, schedule.save());
        Log.event(SRC, "Збережено варіант «" + name + "»");
    }

    public void restore(String name, Schedule schedule) {
        Schedule.Snapshot snapshot = snapshots.get(name);
        if (snapshot == null) {
            throw new IllegalArgumentException("Немає варіанта: " + name);
        }
        schedule.restore(snapshot);
        Log.event(SRC, "Відновлено варіант «" + name + "»");
    }

    public Set<String> names() {
        return snapshots.keySet();
    }
}
