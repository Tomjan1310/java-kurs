package kapitel_03.einfuerung;

import java.util.Scanner;

/**
 * Beispiel 4:
 * Vergleichsoperatoren.
 */
public class K3E4 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Punktzahl: ");
    int punkte = scanner.nextInt();

    System.out.println("Mindestens 50 Punkte: " + (punkte >= 50));
    System.out.println("Weniger als 100 Punkte: " + (punkte < 100));
    System.out.println("Genau 75 Punkte: " + (punkte == 75));
    System.out.println("Nicht 0 Punkte: " + (punkte != 0));

    if (punkte >= 50) {
      System.out.println("Bestanden.");
    } else {
      System.out.println("Nicht bestanden.");
    }

    scanner.close();
  }
}