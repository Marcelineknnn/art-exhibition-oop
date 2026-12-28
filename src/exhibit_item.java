import java.util.Objects;

public abstract class exhibit_item {
    private String title;
    private int yearCreated;

    public exhibit_item() {
        this.title = "Untitled";
        this.yearCreated = 2026;
    }

    public exhibit_item(String title, int yearCreated) {
        this.title = title;
        setYearCreated(yearCreated);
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
        if (yearCreated > 0 && yearCreated <= 2026) {
            this.yearCreated = yearCreated;
        }
    }

    public abstract double getEstimatedValue();

    public abstract artist getCreator();

    public abstract String getCategory();

    public void displayInfo() {
        System.out.println("[" + getCategory() + "] \"" + title + "\" (" + yearCreated + ") | Est. $" + getEstimatedValue());
    }

    @Override
    public String toString() {
        return getCategory() + " \"" + title + "\" (" + yearCreated + ", $" + getEstimatedValue() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof exhibit_item other)) return false;
        return yearCreated == other.yearCreated && Objects.equals(title, other.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, yearCreated);
    }
}