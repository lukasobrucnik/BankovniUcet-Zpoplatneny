package spsobrucnikcz;

// 🏦 Bankovní účet se zpoplatněním
public class BankovniUcetZpoplatneny extends BankovniUcet {
    private double poplatekZaVyber;
    private double poplatekZaVklad;

    public BankovniUcetZpoplatneny(String cisloUctu, String jmenoMajitele,
                                   double poplatekZaVyber, double poplatekZaVklad) {
        super(cisloUctu, jmenoMajitele);
        this.poplatekZaVyber = poplatekZaVyber;
        this.poplatekZaVklad = poplatekZaVklad;
    }

    @Override
    public void vypisInfo() {
        super.vypisInfo();
        System.out.println("Poplatek za výběr: " + poplatekZaVyber + " Kč");
        System.out.println("Poplatek za vklad: " + poplatekZaVklad + " Kč");
    }

    // Přetížená metoda výběru – kontroluje, že účet nepůjde pod nulu
    @Override
    public void vyber(double castka) {
        if (castka <= 0) {
            System.out.println("Nelze vybrat zápornou částku.");
        } else if (stavUctu >= castka + poplatekZaVyber) {
            stavUctu -= (castka + poplatekZaVyber);
            System.out.println(castka + " Kč vybráno, poplatek " + poplatekZaVyber + " Kč stržen.");
        } else {
            System.out.println("Nedostatečný stav účtu pro výběr a poplatek.");
        }
    }

    // Přetížená metoda vkladu – odečítá poplatek za vklad, účet nesmí klesnout pod nulu
    @Override
    public void vklad(double castka) {
        if (castka <= 0) {
            System.out.println("Nelze vložit zápornou částku.");
        } else if (castka > poplatekZaVklad) {
            stavUctu += (castka - poplatekZaVklad);
            System.out.println(castka + " Kč vloženo, poplatek " + poplatekZaVklad + " Kč stržen.");
        } else {
            System.out.println("Vklad je menší než poplatek, nelze provést.");
        }
    }
}
