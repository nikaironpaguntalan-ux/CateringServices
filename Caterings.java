public class Caterings{
   protected String eventType,ClientName,Address,contact,email, venue, servingStyle,PackageSet,Date;
    protected int totalPayment,finalPayment;

    public void addToTotal(int amount){
        totalPayment += amount;
    }

    public void withDiscount(int perc){
        finalPayment = totalPayment - (totalPayment * perc /100);

    }

    public void Displayinfo(){
        System.out.println("Client Name: " + ClientName);
        System.out.println("Event Type: " + eventType);
        System.out.println("Address: " + Address);
        System.out.println("Contact: " + contact);
        System.out.println("Email: " + email);
        System.out.println("Venue: " + venue);
        System.out.println("Serving Style: " + servingStyle);
        System.out.println("Package Set: " + PackageSet);
        System.out.println("Date: " + Date);
        System.out.println("Total Payment: " + totalPayment);
        System.out.println("Final Payment after Discount: " + finalPayment);

    }


}