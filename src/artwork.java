import java.util.Objects;

public class artwork extends exhibit_item {
    private double price;
    private artist creator;

    public artwork() {
        super("Untitled", 2026);
        this.price = 0.0;
        this.creator = new artist();
    }

    public artwork(String title, int yearCreated, double price, artist creator) {
        super(title, yearCreated);
        setPrice(price);
        this.creator = creator;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    @Override
    public artist getCreator() {
        return creator;
    }

    public void setCreator(artist creator) {
        this.creator = creator;
    }

    @Override
    public double getEstimatedValue() {
        return price;
    }

    @Override
    public String getCategory() {
        return "Artwork";
    }

    public void applyDiscount(double percent) {
        if (percent > 0 && percent <= 100) {
            this.price = this.price * (1 - percent / 100.0);
        }
    }

    @Override
    public void displayInfo() {
        String artistName = (creator != null) ? creator.getName() : "Unknown";
        System.out.println("Artwork: \"" + getTitle() + "\" (" + getYearCreated() + ") | Price: $" + price + " | Artist: " + artistName);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof artwork other)) return false;
        if (!super.equals(o)) return false;
        return Double.compare(other.price, price) == 0 && Objects.equals(creator, other.creator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), price, creator);
    }
}
