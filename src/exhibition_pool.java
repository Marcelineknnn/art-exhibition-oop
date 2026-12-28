import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class exhibition_pool {
    private final List<exhibit_item> pool = new ArrayList<>();

    public void add(exhibit_item item) {
        if (item != null) pool.add(item);
    }

    public List<exhibit_item> searchByTitle(String query) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        return pool.stream()
                .filter(i -> i.getTitle().toLowerCase(Locale.ROOT).contains(q))
                .toList();
    }

    public List<exhibit_item> filterByArtistCountry(String country) {
        return pool.stream()
                .filter(i -> i.getCreator() != null && country.equalsIgnoreCase(i.getCreator().getCountry()))
                .toList();
    }

    public List<exhibit_item> sortByValueDesc() {
        return pool.stream()
                .sorted(Comparator.comparingDouble(exhibit_item::getEstimatedValue).reversed())
                .toList();
    }
}
