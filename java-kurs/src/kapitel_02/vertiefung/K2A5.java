package kapitel_02.vertiefung;

import java.util.Locale;
import java.util.Scanner;

public class K2A5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.GERMAN);

        System.out.print("Name des Spiels: ");
        String name = scanner.nextLine();

        System.out.print("Entwicklerstudio: ");
        String studio = scanner.nextLine();
        
        System.out.print("Preis: ");
        double preis = scanner.nextDouble();

        System.out.print("FSK: ");
        int fsk = scanner.nextInt();

        scanner.nextLine();
        System.out.print("Spiele-Kategorie: ");
        String kategorie = scanner.nextLine();

        System.out.println();

        System.out.println("Zusammenfassung");
        System.out.println("Nmae des Spiels: " + name);
        System.out.println("Entwicklerstudio: " + studio);
        System.out.println("Preis: " + preis);
        System.out.println("FSK: " + fsk);
        System.out.println("Kategorie: " + kategorie);

        scanner.close();
    }
}