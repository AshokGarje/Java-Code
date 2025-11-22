import java.util.*;

class Projector {
    private int projectorId;
    private String projectorName;
    private int price;
    private int rating;
    private String availableIn;

    public void setprojectorId(int projectorId) {
        this.projectorId = projectorId;
    }

    public void setProjectorName(String projectorName) {
        this.projectorName = projectorName;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setAvailableIn(String availableIn) {
        this.availableIn = availableIn;
    }

    // getters
    public int getProjectorId() {
        return projectorId;
    }

    public String getProjectorName() {
        return projectorName;
    }

    public int getPrice() {
        return price;
    }

    public int getRating() {
        return rating;
    }

    public String getAvailableIn() {
        return availableIn;
    }

    Projector(int projectorId, String projectorName, int price, int rating, String availableIn) {
        this.projectorId = projectorId;
        this.projectorName = projectorName;
        this.price = price;
        this.rating = rating;
        this.availableIn = availableIn;
    }
}

public class Solution1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Projector[] projector = new Projector[4];

        for (int i = 0; i < projector.length; i++) {
            int projectorId = sc.nextInt();
            sc.nextLine();

            String projectorName = sc.nextLine();

            int price = sc.nextInt();
            sc.nextLine();

            int rating = sc.nextInt();
            sc.nextLine();

            String availableIn = sc.nextLine();

            projector[i] = new Projector(projectorId, projectorName, price, rating, availableIn);

        }

        int rating = sc.nextInt();
        sc.nextLine();

        int id = findMaximumPriceByRating(projector, rating);

        if (id != 0) {
            System.out.println(id);
        } else {
            System.out.println("No such Projector");
        }

        sc.close();

    }

    public static int findMaximumPriceByRating(Projector[] projector, int rating) {
        int maxPrice = 0;
        int id = 0;
        for (int i = 0; i < projector.length; i++) {
            if ((projector[i].getRating() > rating) && (projector[i].getPrice() > maxPrice)
                    && (projector[i].getAvailableIn().equalsIgnoreCase("TataCliq"))) {
                maxPrice = projector[i].getPrice();
                id = projector[i].getProjectorId();
            }
        }
        if (id > 0) {
            return id;
        }
        return 0;
    }

}
