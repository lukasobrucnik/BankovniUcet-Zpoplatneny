package spsobrucnikcz;

public class Main {
    public static void main(String[] args) {

        // Vytvoření běžného účtu
        BankovniUcet bu01 = new BankovniUcet("123456789/0100", "Jan Novák");

        // Vytvoření zpoplatněného účtu s poplatkem 50 Kč za výběr
        BankovniUcetZpoplatneny buz01 = new BankovniUcetZpoplatneny("127-125888/0100", "Pavel Novák", 50);

        System.out.println("=== Účet bu01 ===");
        bu01.vypisInfo();
        System.out.println();

        // Vklad a výběr na běžném účtu
        bu01.vlozPenize(5000);
        bu01.vyberPenize(1500);
        bu01.vyberPenize(4000); // pokus o výběr nad zůstatek
        System.out.println();
        bu01.vypisInfo();

        System.out.println("\n=== Účet buz01 (zpoplatněný) ===");
        buz01.vlozPenize(1000);
        buz01.vyberPenize(200);
        buz01.vypisInfo();
    }
}
