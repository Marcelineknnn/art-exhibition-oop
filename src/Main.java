public class Main {
    public static void main(String[] args) {
        artist a1 = new artist("Abilkhan Kasteev", "Kazakhstan", 1904);
        artist a2 = new artist("Claude Monet", "France", 1840);
        artist a3 = new artist("Abilkhan Kasteev", "Kazakhstan", 1904);
        artwork w1 = new artwork("Turksib", 1969, 45000.0, a1);
        artwork w2 = new artwork("Water Lilies", 1919, 95000.0, a2);
        artwork w3 = new artwork();
        w3.setTitle("Highland");
        w3.setYearCreated(1937);
        w3.setPrice(32000.0);
        w3.setCreator(a1);

        gallery g1 = new gallery("National Museum Hall", "Astana", 10);
        gallery g2 = new gallery("Impressionism Space", "Almaty", 5);

        g1.addArtwork(w1);
        g1.addArtwork(w3);
        g2.addArtwork(w2);

        System.out.println("\nARTISTS:");
        a1.displayInfo();
        a2.displayInfo();

        System.out.println("\nARTWORKS:");
        w1.displayInfo();
        w2.displayInfo();
        w3.displayInfo();

        System.out.println("\nGALLERIES:");
        g1.displayInfo();
        g2.displayInfo();

        System.out.println("\nCOMPARISONS:");
        System.out.println("a1 equals a3: " + a1.equals(a3));
        System.out.println("a1 equals a2: " + a1.equals(a2));

        if (w2.getPrice() > w1.getPrice()) {
            System.out.println(w2.getTitle() + " is more expensive ($" + w2.getPrice() +
                    ") than " + w1.getTitle() + " ($" + w1.getPrice() + ")");
        }

        if (g2.getTotalCollectionValue() > g1.getTotalCollectionValue()) {
            System.out.println(g2.getName() + " has a higher collection value than " + g1.getName());
        } else {
            System.out.println(g1.getName() + " has a higher collection value than " + g2.getName());
        }
        exhibition_pool pool = new exhibition_pool();
        painting p1 = new painting("Turksib", 1969, 45000.0, a1, "Oil on canvas");
        painting p2 = new painting("Water Lilies", 1919, 95000.0, a2, "Oil on canvas");
        sculpture s1 = new sculpture("Steppe Guardian", 1985, 30000.0, a1, "Bronze");

        pool.add(p1);
        pool.add(p2);
        pool.add(s1);

        System.out.println("\nPOOL - SORTED BY VALUE DESC:");
        pool.sortByValueDesc().forEach(exhibit_item::displayInfo);

        System.out.println("\nPOOL - FILTER BY KAZAKHSTAN:");
        pool.filterByArtistCountry("Kazakhstan").forEach(System.out::println);

        System.out.println("\nPOOL - SEARCH 'Water':");
        pool.searchByTitle("Water").forEach(System.out::println);
    }
}