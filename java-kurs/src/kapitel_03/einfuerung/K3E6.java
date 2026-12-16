package kapitel_03;

import java.util.Scanner;

/**
 * Beispiel 6:
 * Strings korrekt vergleichen.
 */
public class K3E6 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Benutzername: ");
    String benutzername = scanner.nextLine();

    if (benutzername.equalsIgnoreCase("admin")) {
      System.out.println("Benutzername erkannt.");
    } else {
      System.out.println("Unbekannter Benutzername.");
    }

    System.out.print("Passwort: ");
    String passwort = scanner.nextLine();

    if (passwort.equals("java123")) {
      System.out.println("Passwort korrekt.");
    } else {
      System.out.println("Passwort falsch.");
    }

    scanner.close();
  }
}