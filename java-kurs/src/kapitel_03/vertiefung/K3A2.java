package kapitel_03.vertiefung;

import java.util.Scanner;

public class K3A2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Was ist deine Note?");
        int note = scanner.nextInt();

        if (note > 6 || note < 1) {
            System.out.println("Ungültige Note.");
        } else if (note == 6) {
            System.out.println("Ungenügend");
        } else if (note == 5) {
            System.out.println("Mangelhaft");
        } else if (note == 4) {
            System.out.println("Ausreichend");
        } else if (note == 3) {
            System.out.println("Befriedigend");
        } else if (note == 2) {
            System.out.println("Gut");
        } else
            System.out.println("Sehr gut");

        scanner.close();
    }
}
