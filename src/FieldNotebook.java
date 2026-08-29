import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FieldNotebook {
    private String owner;
    private List<Describable> entries;

    public FieldNotebook(String owner) {
        this.owner = owner;
        this.entries = new ArrayList<>();
    }

    public void add(Describable entry) {
        entries.add(entry);
    }

    public List<Sighting> getSightings() {
        return entries.stream()
                .filter(entry -> entry instanceof Sighting)
                .map(entry -> (Sighting) entry)
                .collect(Collectors.toList());
    }

    public int totalOrganisms() {
        return getSightings().stream()
                .mapToInt(Sighting::getCount)
                .sum();
    }

    public List<String> speciesSeen() {
        return getSightings().stream()
                .map(Sighting::getSpecies)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public String busiestSpecies() {
        Map<String, Integer> totals = new HashMap<>();

        for (Sighting s : getSightings()) {
            totals.merge(s.getSpecies(), s.getCount(), Integer::sum);
        }

        return totals.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public List<Sighting> sightingsOver(int n) {
        return getSightings().stream()
                .filter(s -> s.getCount() > n)
                .collect(Collectors.toList());
    }

    public void report() {
        System.out.printf("--- %s's notebook --- %n", owner);

        for (Sighting s : getSightings()) {
            System.out.println("  " + s.describe());
        }
    }

    public void describeAll() {
        for (Describable entry : entries) {
            System.out.println("  " + entry.describe());
        }
    }
}
