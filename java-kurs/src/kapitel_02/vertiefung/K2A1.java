package kapitel_02.vertiefung;

import java.util.Locale;
import java.util.Scanner;

public class K2A1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.GERMAN);

        System.out.println("Gib deine 1.Zahl ein:");
        int erste_zahl = scanner.nextInt();
        System.out.println("Gib diene 2.Zahl ein:");
        int zweite_zahl = scanner.nextInt();

        System.out.println(erste_zahl + " geteilt durch " + zweite_zahl + " ergibt " + (erste_zahl / zweite_zahl));

       scanner.close(); 

       /* Wenn die zweite Zahl = 0 ist wird folgendes ausgegeben: 
       Exception in thread "main" java.lang.ArithmeticException: / by zero
        at kapitel_02.vertiefung.K2A1.main(K2A1.java:16) */
    }
}
