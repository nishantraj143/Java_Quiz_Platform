import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class FocusTracker {
    private int switches;
    private final List<String> events = new ArrayList<>();
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
    public void recordSwitch() {
        switches++;
        events.add(LocalDateTime.now().format(FORMAT) + " - Application window lost focus");
    }
    public int getSwitches() { return switches; }
    public List<String> getEvents() { return Collections.unmodifiableList(events); }
}
