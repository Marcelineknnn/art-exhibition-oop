import java.util.Objects;

public class artwork {
    private String title;
    private int yearCreated;
    private double price;
    private artist creator;

    public artwork() {
        this.title = "Untitled";
        this.yearCreated = 2026;
        this.price = 0.0;
        this.creator = new artist();
    }

    public artwork(String title, int yearCreated, double price, artist creator) {
        this.title = title;
        this.yearCreated = yearCreated;
        setPrice(price);
        this.creator = creator;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYearCreated() {
        return yearCreated;
    }

    public void setYearCreated(int yearCreated) {
        this.yearCreated = yearCreated;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public artist getCreator() {
        return creator;
    }

    public void setCreator(artist creator) {
        this.creator = creator;
    }

    public void applyDiscount(double percent) {
        if (percent > 0 && percent <= 100) {
            this.price = this.price * (1 - percent / 100.0);
        }
    }

    public void displayInfo() {
        String artistName = (creator != null) ? creator.getName() : "Unknown";
        System.out.println("Artwork: \"" + title + "\" (" + yearCreated + ") | Price: $" + price + " | Artist: " + artistName);
    }

    @Override
    public String toString() {
        return "\"" + title + "\" (" + yearCreated + ", $" + price + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof artwork other)) return false;
        return yearCreated == other.yearCreated &&
                Double.compare(other.price, price) == 0 &&
                Objects.equals(title, other.title) &&
                Objects.equals(creator, other.creator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, yearCreated, price, creator);
    }
}
