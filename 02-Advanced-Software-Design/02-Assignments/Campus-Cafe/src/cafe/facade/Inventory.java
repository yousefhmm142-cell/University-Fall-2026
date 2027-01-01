package cafe.facade;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Subsystem class: counts portions left in stock. */
public class Inventory {
    private final Map<String, Integer> stock = new LinkedHashMap<>();

    public void add(String ingredient, int portions) { stock.merge(ingredient, portions, Integer::sum); }

    /** Takes everything or nothing. Returns the missing ingredient, or null when all were taken. */
    public String reserve(List<String> ingredients) {
        Map<String, Integer> needed = new LinkedHashMap<>();
        for (String ingredient : ingredients) {
            needed.merge(ingredient, 1, Integer::sum);
        }
        for (Map.Entry<String, Integer> entry : needed.entrySet()) {
            if (available(entry.getKey()) < entry.getValue()) {
                return entry.getKey();
            }
        }
        needed.forEach((ingredient, count) -> add(ingredient, -count));
        return null;
    }

    public void release(List<String> ingredients) {
        for (String ingredient : ingredients) {
            add(ingredient, 1);
        }
    }

    public int available(String ingredient) { return stock.getOrDefault(ingredient, 0); }

    public Map<String, Integer> levels() { return new LinkedHashMap<>(stock); }
}
