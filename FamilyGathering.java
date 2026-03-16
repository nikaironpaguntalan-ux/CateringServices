import java.util.Scanner;

public class FamilyGathering extends Caterings {
    private int numberOfFamilies;

    public void inputDetails(Scanner sc) {
        System.out.print("Enter Number of Families Attending: ");
        numberOfFamilies = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Address: ");
        Address = sc.nextLine();

        System.out.print("Enter Contact: ");
        contact = sc.nextLine();

        System.out.print("Enter Email: ");
        email = sc.nextLine();

        System.out.print("Enter Event Date: ");
        Date = sc.nextLine();

        eventType = "Family Gathering";

        
        System.out.println("Choose Venue:");
        System.out.println("1 Garden (+5000)");
        System.out.println("2 Beach (+6000)");
        System.out.println("3 Grand Hall (+7000)");
        System.out.println("4 Offsite (+1500)");
        System.out.print("Enter choice: ");
        int v = sc.nextInt();
        sc.nextLine();
        if(v == 1) { venue = "Garden"; addToTotal(5000); }
        else if(v == 2) { venue = "Beach"; addToTotal(6000); }
        else if(v == 3) { venue = "Grand Hall"; addToTotal(7000); }
        else if(v == 4) { venue = "Offsite"; addToTotal(1500); }
        else { venue = "Custom Venue"; }


        System.out.println("Serving Style:");
        System.out.println("1 Buffet");
        System.out.println("2 Packed");
        System.out.print("Enter choice: ");
        int s = sc.nextInt();
        sc.nextLine();

        if(s == 1) {
            servingStyle = "Buffet";
            System.out.println("\nChoose Buffet Package:");
            System.out.println("1 Set A (10-30 pax) = 30000");
            System.out.println("2 Set B (31-60 pax) = 50000");
            System.out.println("3 Set C (61-100 pax) = 80000");
            System.out.print("Enter your choice: ");
            int set = sc.nextInt();
            sc.nextLine();
            if(set == 1) { PackageSet = "Buffet Set A"; addToTotal(30000); }
            else if(set == 2) { PackageSet = "Buffet Set B"; addToTotal(50000); }
            else if(set == 3) { PackageSet = "Buffet Set C"; addToTotal(80000); }
            else { PackageSet = "Custom Buffet"; }
        } else if(s == 2) {
            servingStyle = "Packed";
            System.out.println("Packed meals selected.");
            System.out.println("Do you want Eco-friendly Packaging? (1 Yes +1000, 2 No)");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if(choice == 1) { addToTotal(1000); }
            PackageSet = "Packed Meals";
        } else {
            servingStyle = "Custom Style";
            PackageSet = "Custom Package";
        }

    
        System.out.println("\nDo you want to add Sound System? (1 Yes +3000, 2 No)");
        System.out.print("Enter choice: ");
        int sound = sc.nextInt();
        sc.nextLine();
        if(sound == 1) { addToTotal(3000); }

        
    
        System.out.println("Total before discount: " + totalPayment);
        
        // Discount
        System.out.println("Discount? 1 Senior/PWD 20%  2 None");
        System.out.print("Enter Input: ");
        int d = sc.nextInt();
        sc.nextLine();
        if(d == 1) { withDiscount(20); }
        else { finalPayment = totalPayment; }

    
        System.out.println("Payment Options:");
        System.out.println("1 50% Deposit");
        System.out.println("2 Full Cash Payment");
        System.out.print("Enter choice: ");
        int pay = sc.nextInt();
        sc.nextLine();
        if(pay == 1) {
            System.out.println("Deposit Amount: " + (finalPayment / 2));
        } else if(pay == 2) {
            System.out.println("Full Payment Amount: " + finalPayment);
        }
    }

    public void Displayinfo() {
        super.Displayinfo();
        System.out.println("Number of Families: " + numberOfFamilies);
        System.out.println("Total before discount: " + totalPayment);
        System.out.println("Final Payment after discount: " + finalPayment);
    }
}
