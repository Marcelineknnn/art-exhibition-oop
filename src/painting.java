import java.util.Objects;

public class painting extends artwork {
    private String medium;

    public painting(String title, int yearCreated, double price, artist creator, String medium) {
        super(title, yearCreated, price, creator);
        this.medium = medium;
    }

    public String getMedium() { return medium; }

    @Override
    public String getCategory() { return "Painting (" + medium + ")"; }

    @Override
    public double getEstimatedValue() {
        return getPrice() * 1.10; // archival framing adjustment
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof painting other)) return false;
        return super.equals(o) && Objects.equals(medium, other.medium);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), medium);
    }
}