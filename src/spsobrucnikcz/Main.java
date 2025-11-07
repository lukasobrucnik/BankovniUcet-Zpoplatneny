package spsobrucnikcz;

public class Main {
    public static void main(String[] args) {

        // Vytvoření nového účtu – stav = 0 Kč
        BankovniUcet ucet = new BankovniUcet("123456789/0100", "Jan Novák");

        ucet.vypisInfo();
        System.out.println();

        // Vklad a výběr
        ucet.vlozPenize(5000);
        ucet.vyberPenize(1500);
        ucet.vyberPenize(4000); // pokus o výběr nad zůstatek

        System.out.println();
        ucet.vypisInfo();
    }
}
