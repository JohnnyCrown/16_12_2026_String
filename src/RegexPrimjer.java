import java.util.Scanner;

public class RegexPrimjer {
    public static void main(String[] args) {
        String text = "hh ee  lll ooo";
        String[] znakovi = text.split("\\s");

        for (String s : znakovi) {
            System.out.println(s);
        }

        System.out.println();
        System.out.println("***Zadatak***");

//        Zadatak 1:
//
//        Napišite program koji učitava niz znakova sa standardnog ulaza i ispisuje koliko ima slova,
//        koliko brojeva i koliko "ostalih znakova".
//        Npr. ako je uneseni niz znakova "Danas je 27.02.2010.", program treba ispisati:
//
//        Slova: 7
//        Brojevi: 8
//        Ostali znakovi: 5

        Scanner sc = new Scanner(System.in);
        System.out.println("Unesite niz znakova:");
        String input = sc.nextLine();

        String[] characters = input.split("");

        int slova = 0;
        int brojevi = 0;
        int ostali = 0;

        for (String znak : characters) {
            if (znak.matches("[a-zA-Z]")) {
                slova++;
            } else if (znak.matches("\\d")) {
                brojevi++;
            } else {
                ostali++;
            }
        }

        System.out.println("Slova: " + slova);
        System.out.println("Brojevi: " + brojevi);
        System.out.println("Ostali znakovi: " + ostali);
    }
}
