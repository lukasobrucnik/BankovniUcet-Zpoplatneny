package spsobrucnikcz;

public class BankovniUcetZpoplatneny extends BankovniUcet {

    private double poplatekZaVyber;

    public BankovniUcetZpoplatneny(String cisloUctu, String jmenoMajitele, double poplatekZaVyber) {
        super(cisloUctu, jmenoMajitele);
        this.poplatekZaVyber = poplatekZaVyber;
    }

    // 🏦 Přepis metody pro výběr, aby se započítal i poplatek
    @Override
    public void vyberPenize(double castka) {
        double celkovaCastka = castka + poplatekZaVyber;

        if (castka <= 0) {
            System.out.println("Částka pro výběr musí být kladná!");
        } else if (celkovaCastka > getStavUctu()) {
            System.out.println("Nedostatek peněz na účtu (včetně poplatku " + poplatekZaVyber + " Kč)!");
        } else {
            // použijeme přímý přístup na chráněnou proměnnou stavUctu
            stavUctu -= celkovaCastka;
            System.out.println("Vybráno " + castka + " Kč, poplatek " + poplatekZaVyber + " Kč.");
        }
    }

    // 🧾 Přepis výpisu informací o účtu
    @Override
    public void vypisInfo() {
        super.vypisInfo();
        System.out.println("Poplatek za výběr je: " + poplatekZaVyber + " Kč");
    }

    // ✅ Getter a setter pro poplatek (pokud bys ho chtěl měnit)
    public double getPoplatekZaVyber() {
        return poplatekZaVyber;
    }

    public void setPoplatekZaVyber(double poplatekZaVyber) {
        this.poplatekZaVyber = poplatekZaVyber;
    }
}
