package kapitel_03.einfuerung;

import java.util.Scanner;

/**
 * Beispiel 3:
 * Unterscheidung mit if, else if und else.
 */
public class K3E3 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Gib eine ganze Zahl ein: ");
    int zahl = scanner.nextInt();

    if (zahl > 0) {
      System.out.println("Die Zahl ist positiv.");
    } else if (zahl < 0) {
      System.out.println("Die Zahl ist negativ.");
    } else {
      System.out.println("Die Zahl ist null.");
    }

    scanner.close();
  }
}