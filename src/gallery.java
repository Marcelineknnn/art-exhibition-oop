import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class gallery {
    private String name;
    private String city;
    private int capacity;
    private List<artwork> artworks;

    public gallery() {
        this.name = "City Art Gallery";
        this.city = "Astana";
        this.capacity = 20;
        this.artworks = new ArrayList<>();
    }

    public gallery(String name, String city, int capacity) {
        this.name = name;
        this.city = city;
        setCapacity(capacity);
        this.artworks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    public List<artwork> getArtworks() {
        return artworks;
    }

    public void addArtwork(artwork item) {
        if (item == null) return;
        if (artworks.size() < capacity) {
            artworks.add(item);
            System.out.println("Added " + item + " to " + name);
        } else {
            System.out.println("Gallery \"" + name + "\" is full. Cannot add " + item);
        }
    }

    public double getTotalCollectionValue() {
        double sum = 0.0;
        for (artwork item : artworks) {
            sum += item.getPrice();
        }
        return sum;
    }

    public void displayInfo() {
        System.out.println("Gallery: " + name + " (" + city + ") | Artworks: " + artworks.size() +
                "/" + capacity + " | Total Value: $" + getTotalCollectionValue());
    }

    @Override
    public String toString() {
        return name + " [" + city + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof gallery other)) return false;
        return capacity == other.capacity &&
                Objects.equals(name, other.name) &&
                Objects.equals(city, other.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, city, capacity);
    }
}