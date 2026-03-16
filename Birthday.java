import java.util.Scanner;

public class Birthday extends Caterings {
    private String celebrantName;

    public void inputDetails(Scanner sc) {

        System.out.print("Enter Celebrant's Name: ");
        celebrantName = sc.nextLine();
        sc.nextLine();

        System.out.print("Enter Address: ");
        Address = sc.nextLine();

        System.out.print("Enter Contact: ");
        contact = sc.nextLine();

        System.out.print("Enter Email: ");
        email = sc.nextLine();

        System.out.print("Enter Event Date: ");
        Date = sc.nextLine();

        eventType = "Birthday";

        PackageSelection pkg = new PackageSelection();
        PackageSet = pkg.choosePackage(sc);
        addToTotal(pkg.getPackageCost());

        Venue v = new Venue();
        venue = v.chooseVenue(sc);
        addToTotal(v.getVenueCost());

    
        System.out.print("Do you want to avail Magician/Clown? (1 Yes / 2 No)");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        if(choice == 1) {
            addToTotal(2000);
        }
        

        System.out.println("Total before discount: " + totalPayment);

    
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
        System.out.println("Celebrant: " + celebrantName);
        System.out.println("Total before discount: " + totalPayment);
        System.out.println("Final Payment after discount: " + finalPayment);
    }
}