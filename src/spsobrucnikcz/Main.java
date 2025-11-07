package spsobrucnikcz;

public class Main {
    public static void main(String[] args) {
        BankovniUcetZpoplatneny ucet = new BankovniUcetZpoplatneny(
                "123456789", "Lukáš Obručník", 5, 2);

        ucet.vypisInfo();
        System.out.println();

        // Zkusíme vklad
        ucet.vklad(100);
        ucet.vypisInfo();
        System.out.println();

        // Zkusíme výběr
        ucet.vyber(50);
        ucet.vypisInfo();
        System.out.println();

        // Výběr větší než stav
        ucet.vyber(50);
        ucet.vypisInfo();
        System.out.println();

        // Malý vklad menší než poplatek
        ucet.vklad(1);
        ucet.vypisInfo();
    }
}
