package kapitel_03.einfuerung;

import java.util.Scanner;

/**
 * Beispiel 5:
 * Logische Operatoren.
 */
public class K3E5 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Alter: ");
    int alter = scanner.nextInt();

    System.out.print("Hast du eine Erlaubnis? (true/false): ");
    boolean hatErlaubnis = scanner.nextBoolean();

    if (alter >= 18 || hatErlaubnis) {
      System.out.println("Teilnahme erlaubt.");
    } else {
      System.out.println("Teilnahme nicht erlaubt.");
    }

    if (alter >= 12 && alter <= 18) {
      System.out.println("Du bist im Jugendalter.");
    } else {
      System.out.println("Du bist nicht im Jugendalter.");
    }

    if (!hatErlaubnis) {
      System.out.println("Es liegt keine Erlaubnis vor.");
    }

    scanner.close();
  }
}