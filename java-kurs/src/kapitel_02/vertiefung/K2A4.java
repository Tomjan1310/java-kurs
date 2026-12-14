package kapitel_02.vertiefung;

import java.util.Locale;
import java.util.Scanner;

public class K2A4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.GERMAN);

        System.out.println("Vorname: ");
        String vorname = scanner.nextLine();

        System.out.println("Nachname: ");
        String nachname = scanner.nextLine();

        System.out.println("Alter ");
        int alter = scanner.nextInt();

        System.out.println("Große in Metern: ");
        double große = scanner.nextDouble();

        scanner.nextLine();
        System.out.println("Lieblingsfach: ");
        String fach = scanner.nextLine();
        
        System.out.println("Deine Profilkarte");
        System.out.println("-----------");
        System.out.println("Name: " + vorname + " "+ nachname);
        System.out.println("Alter: " + alter);
        System.out.println("Größe: " + große + "m");
        System.out.println("Liebligsfach: " + fach);
        
        scanner.close();
    }
}
