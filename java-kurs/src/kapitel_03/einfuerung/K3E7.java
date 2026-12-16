package kapitel_03;

import java.util.Scanner;

/**
 * Beispiel 7:
 * Eingaben prüfen.
 */
public class K3E7 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Gib dein Alter ein: ");
    int alter = scanner.nextInt();

    if (alter < 0) {
      System.out.println("Ein Alter kann nicht negativ sein.");
    } else if (alter > 130) {
      System.out.println("Dieses Alter ist sehr unwahrscheinlich.");
    } else if (alter >= 18) {
      System.out.println("Du bist volljährig.");
    } else {
      System.out.println("Du bist noch nicht volljährig.");
    }

    scanner.close();
  }
}