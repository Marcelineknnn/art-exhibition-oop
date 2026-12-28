import java.util.Objects;

public class sculpture extends artwork {
    private String material;

    public sculpture(String title, int yearCreated, double price, artist creator, String material) {
        super(title, yearCreated, price, creator);
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public String getCategory() {
        return "Sculpture (" + material + ")";
    }

    @Override
    public double getEstimatedValue() {
        return getPrice() * 1.15; // pedestal/transport adjustment
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof sculpture other)) return false;
        return super.equals(o) && Objects.equals(material, other.material);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), material);
    }
}