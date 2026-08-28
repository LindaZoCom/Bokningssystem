public class BookingApp {
    public static void main(String[] args) {

        String customerName = "Amina";
        int numberOfGuests = 3;
        double pricePerGuest = 249.99;
        boolean bookingConfirmed = true;
        char bookingCode = 'A';

        numberOfGuests = 4;

        double totalPrice = numberOfGuests * pricePerGuest;
        double studentDiscount = 50.0;
        double totalDiscount = numberOfGuests * studentDiscount;
        double priceAfterDiscount = totalPrice - totalDiscount;




        System.out.println("Kund: " + customerName);
        System.out.println("Antal gäster: " + numberOfGuests);
        System.out.println("Pris per gäst: " + pricePerGuest + " kr");
        System.out.println("Bekräftad: " + bookingConfirmed);
        System.out.println("Bokningskod: " + bookingCode);
        System.out.println("Totalt pris: " + totalPrice + " kr");
        System.out.println("Total rabatt: " + totalDiscount + " kr");
        System.out.println("Pris efter rabatt: " + priceAfterDiscount + " kr");


    }
}
