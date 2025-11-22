import java.util.*;

class Resort {
    private int resortId;
    private String resortName;
    private String category;
    private double price;
    private double rating;

    public void setResortId(int resortId) {
        this.resortId = resortId;
    }

    public void setResortName(String resortName) {
        this.resortName = resortName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getResortId() {
        return resortId;
    }

    public String getResortName() {
        return resortName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public double getRating() {
        return rating;
    }

    public Resort(int resortId, String resortName, String category, double price, double rating) {
        this.resortId = resortId;
        this.resortName = resortName;
        this.category = category;
        this.price = price;
        this.rating = rating;
    }
}

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Resort[] resort = new Resort[4];

        for (int i = 0; i < resort.length; i++) {
            int resortId = sc.nextInt();
            sc.nextLine();
            String resortName = sc.nextLine();
            String category = sc.nextLine();
            double price = sc.nextDouble();
            sc.nextLine();
            double rating = sc.nextDouble();
            sc.nextLine();
            resort[i] = new Resort(resortId, resortName, category, price, rating);
        }
        String inpCategory = sc.nextLine();
        int avgPrice = findAveragePriceByCategory(resort, inpCategory);

        if (avgPrice > 0) {
            System.out.println("Average price of the 3 Star Resort: " + avgPrice);
        } else {
            System.out.println("There are no such available resort");
        }

        sc.close();
    }

    public static int findAveragePriceByCategory(Resort[] resort, String inpCategory) {
        int avgAmount = 0;
        int count = 0;
        int avgPrice = 0;
        for (int i = 0; i < resort.length; i++) {
            if ((resort[i].getCategory().equalsIgnoreCase(inpCategory)) && (resort[i].getRating() > 4)) {
                avgPrice += resort[i].getPrice();
                count++;
            }
            if (count > 0) {
                avgAmount = avgPrice / count;
            }
        }
        return avgAmount;
    }

}
