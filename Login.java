import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CATERING SERVICE LOGIN ===");

    
        System.out.print("Enter Client Name: ");
        String clientName = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Event Date: ");
        String date = sc.nextLine();

        
        System.out.println("\nChoose Occasion Type:");
        System.out.println("1 Birthday");
        System.out.println("2 Wedding");
        System.out.println("3 Family Gathering");
        System.out.print("Enter choice (1-3): ");
        int choice = sc.nextInt();
        sc.nextLine();
        System.out.println("");

        Caterings booking;

        if(choice == 1) {
            booking = new Birthday();
            booking.ClientName = clientName;
            booking.Address = address;
            booking.contact = contact;
            booking.email = email;
            booking.Date = date;
            ((Birthday) booking).inputDetails(sc);
        } else if(choice == 2) {
            booking = new Wedding();
            booking.ClientName = clientName;
            booking.Address = address;
            booking.contact = contact;
            booking.email = email;
            booking.Date = date;
            ((Wedding) booking).inputDetails(sc);
        } else if(choice == 3) {
            booking = new FamilyGathering();
            booking.ClientName = clientName;
            booking.Address = address;
            booking.contact = contact;
            booking.email = email;
            booking.Date = date;
            ((FamilyGathering) booking).inputDetails(sc);
        } else {
            System.out.println("Invalid choice.");
            return;
        }
        System.out.println("\n=== BOOKING SUMMARY ===");
        booking.Displayinfo();

        sc.close();
    }
}
