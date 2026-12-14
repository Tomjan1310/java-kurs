package kapitel_03.einfuerung;

import java.util.Scanner;

/**
 * Beispiel 1:
 * Einfache if-Anweisung.
 */
public class K3E1 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Wie alt bist du? ");
    int alter = scanner.nextInt();

    if (alter >= 18) {
      System.out.println("Du bist volljährig.");
    }

    System.out.println("Programm beendet.");

    scanner.close();
  }
}