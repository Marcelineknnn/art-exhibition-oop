import java.util.Objects;

public class artist {
    private String name;
    private String country;
    private int birthYear;

    public artist() {
        this.name = "Unknown Artist";
        this.country = "Unknown";
        this.birthYear = 1900;
    }

    public artist(String name, String country, int birthYear) {
        this.name = name;
        this.country = country;
        setBirthYear(birthYear);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        if (birthYear > 0 && birthYear <= 2026) {
            this.birthYear = birthYear;
        }
    }

    public int getAgeInYear(int year) {
        return year - birthYear;
    }

    public void displayInfo() {
        System.out.println("Artist: " + name + " | Country: " + country + " | Born: " + birthYear);
    }

    @Override
    public String toString() {
        return name + " (" + country + ", b. " + birthYear + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof artist other)) return false;
        return birthYear == other.birthYear &&
                Objects.equals(name, other.name) &&
                Objects.equals(country, other.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, country, birthYear);
    }
}