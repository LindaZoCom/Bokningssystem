import java.util.Scanner;

public class BookingApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 3) {
            System.out.println("=== Bokningssystem ===");
            System.out.println("1. Skapa bokning");
            System.out.println("2. Visa exempelbokning");
            System.out.println("3. Avsluta");

            System.out.println("Välj ett alternativ: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Vad heter kunden? ");
                    String customerName = scanner.nextLine();

                    System.out.print("Hur många gäster? ");
                    int numberOfGuests = scanner.nextInt();
                    scanner.nextLine();

                    //Lösningsidé 1 för Gemensam uppgift
//                    if (numberOfGuests <= 0) {
//                        System.out.println("Antal gäster måste vara minst 1.");
//                    } else if (numberOfGuests >= 10) {
//                        System.out.println("\nBokning skapad för " + customerName + ".");
//                        System.out.println("Stor gruppbokning.");
//                    } else if (numberOfGuests >= 5) {
//                        System.out.println("\nBokning skapad för " + customerName + ".");
//                        System.out.println("Gruppbokning med rabatt.");
//                    } else {
//                        System.out.println("\nBokning skapad för " + customerName + ".");
//                        System.out.println("Vanlig bokning.");
//                    }
//                }

//                    //Lösnings idé 2 för Gemensam uppgift
                    if (numberOfGuests <= 0) {
                        System.out.println("Antal gäster måste vara minst 1.");
                    } else {
                        System.out.println("\nBokning skapad för " + customerName + ".");

                        if (numberOfGuests >= 10) {
                            System.out.println("Stor gruppbokning.");
                        } else if (numberOfGuests >= 5) {
                            System.out.println("Gruppbokning med rabatt.");
                        } else {
                            System.out.println("Vanlig bokning.");
                        }
                    }
                }

                    case 2 -> {
                    System.out.println("Exempelbokning: ");
                    System.out.println("Kund: Amina");
                    System.out.println("Antal gäster: 4 ");
                }
                case 3 -> System.out.println("Tack och hej!");
                default -> System.out.println("Ogiltigt menyval. Försök igen.");
            }

        }
    }
}
