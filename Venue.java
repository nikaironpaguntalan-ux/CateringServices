import java.util.Scanner;

public class Venue {
    private String venueName;
    private int venueCost;

    public String chooseVenue(Scanner sc) {
        System.out.println("Choose Venue:");
        System.out.println("[1] Garden = 20000");
        System.out.println("[2] Ballroom = 40000");
        System.out.println("[3] Beach = 60000");
        System.out.println("[4] Jacuzzi = 100000");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        if(choice == 1) {
            venueName = "Garden";
            venueCost = 20000;
        } else if(choice == 2) {
            venueName = "Ballroom";
            venueCost = 40000;
        } else if(choice == 3) {
            venueName = "Beach";
            venueCost = 60000;
        } else if(choice == 4) {
            venueName = "Jacuzzi";
            venueCost = 100000;

        } else {
            venueName = "Custom";
            venueCost = 0;
        }
        return venueName;
    }

    public int getVenueCost() {
        return venueCost;
    }
}