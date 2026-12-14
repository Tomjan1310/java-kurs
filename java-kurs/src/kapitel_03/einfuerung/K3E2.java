package kapitel_03.einfuerung;

import java.util.Scanner;

/**
 * Beispiel 2:
 * if und else.
 */
public class K3E2 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Wie alt bist du? ");
    int alter = scanner.nextInt();

    if (alter >= 18) {
      System.out.println("Du bist volljährig.");
    } else {
      System.out.println("Du bist noch nicht volljährig.");
    }

    scanner.close();
  }
}