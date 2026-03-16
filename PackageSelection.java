import java.util.Scanner;


public class PackageSelection {
    private String packageName;
    private int packageCost;

    public String choosePackage(Scanner sc) {
        System.out.println("\nChoose Package Set:");
        System.out.println("1 Set A (15-30 pax) = 30000");
        System.out.println("2 Set B (31-60 pax) = 50000");
        System.out.println("3 Set C (61-100 pax) = 80000");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if(choice == 1) {
            packageName = "Set A";
            packageCost = 30000;
        } else if(choice == 2) {
            packageName = "Set B";
            packageCost = 50000;
        } else if(choice == 3) {
            packageName = "Set C";
            packageCost = 80000;
        } else {
            packageName = "Custom";
            packageCost = 0;
        }
        return packageName;
    }

    public int getPackageCost() {
        return packageCost;
    }
}