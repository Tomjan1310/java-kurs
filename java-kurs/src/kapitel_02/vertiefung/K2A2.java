package kapitel_02.vertiefung;

import java.util.Scanner;

public class K2A2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.err.println("Wie viele Minuten sollen umgerechnet werden?");
        int minuten = scanner.nextInt();

        int tage = minuten / (24 * 60);
        int stunden = (minuten % (24 * 60)) / 60;
        int restMinuten = minuten % 60;

        System.out.println(minuten + " Minuten entspechen " + tage + " Tagen, " + stunden + " Stunden und " + restMinuten + " Minuten.");

        scanner.close();
    }
}
