package kapitel_02.vertiefung;

import java.util.Scanner;

public class K2A3 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Alter: ");
    int alter = scanner.nextInt();

    scanner.nextLine();

    System.out.print("Lieblingsspiel: ");
    String spiel = scanner.nextLine();

    System.out.println("Alter: " + alter);
    System.out.println("Lieblingsspiel: " + spiel);

    scanner.close();
  }
}

/*
 * Es fragt nach Alter und gibt dann "Lieblingsspiel: Alter: 16
 * Lieblingsspiel:" aus.
 */

/*
 * Es fragt nur nach dem Alter, frage nach lieblingsspiel wird übersprungen, da
 * das "scanner.nextLine()" in Z.12 nich vorhanden war;
 */
