package kapitel_03.vertiefung;

import java.util.Scanner;

public class K3A3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Wie alt bist du?");
        int alter = scanner.nextInt();

        System.out.println("Alter" + alter);
        if (alter < 6) {
            System.out.println("Ticketpreis: kostenlos");
        } else if (alter >= 6 && alter <= 17) {
            System.out.println("Ticketpreis: 6 Euro");
        } else if (alter >= 18 && alter <= 64) {
            System.out.println("Ticketpreis: 10 Euro");
        } else if (alter >= 65) {
            System.out.println("Ticketpreis:");
        } else
            System.out.println("Ungültige Eingabe");

        scanner.close();
    }
}
