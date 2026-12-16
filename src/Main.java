public class Main {
    public static void main(String[] args) {
        String test = "Danas je srijeda!";
        String test1 = "\tDanas je srijeda!\n";
        String test2 = "\u0044anas je srijeda!\n";

        System.out.print(test + test1 + test2);

        System.out.println();
        System.out.println("***Metode klase String***");
        System.out.println();

        System.out.println("Duljina stringa= " + test.length());
        System.out.println("Znak na indexu= " + test.charAt(3));
        System.out.println("Gdje se nalazi znak s= " + test.indexOf('s'));
        System.out.println("Zavrsava sa s= " + test.endsWith("s"));
        System.out.println("Zavrsava sa a!= " + test.endsWith("a!"));
        System.out.println("Pretvori u velika slova= " + test.toUpperCase());
        System.out.println("Pretvori u mala slova= " + test.toLowerCase());
        System.out.println("Uklanjanje razmaka= " + test.replace(" ", ""));
        System.out.println("Uklanjanje razmaka ispred i iza= " + test.trim());
        System.out.println("Razdvajanje stringa");
        String[] razdvajanje = test.split("\\s");
        for (String s : razdvajanje) {
            System.out.println(s);
        }
        System.out.println("***Usporedba stringova***");
        System.out.println(test == test2);
        System.out.println(test.equals(test2));
    }
}