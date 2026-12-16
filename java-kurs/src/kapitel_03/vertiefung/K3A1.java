package kapitel_03.vertiefung;

import java.util.Scanner;

public class K3A1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Wie alt bist du?");
        int alter = scanner.nextInt();

        System.out.println("Alter:" + alter);
        if (alter >= 18) {
            System.out.println("Du bist volljährig.");
        } else 
            System.out.println("Du bist noch nicht volljährig.");
        
            scanner.close();
    }

}
