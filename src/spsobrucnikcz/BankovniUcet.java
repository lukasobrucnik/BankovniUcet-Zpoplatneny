package spsobrucnikcz;

// 🔒 Základní bankovní účet
public class BankovniUcet {
    protected final String cisloUctu;
    private String jmenoMajitele;
    protected double stavUctu;

    // Konstruktor
    public BankovniUcet(String cisloUctu, String jmenoMajitele) {
        this.cisloUctu = cisloUctu;
        this.jmenoMajitele = jmenoMajitele;
        this.stavUctu = 0;
    }

    // Metoda pro výpis informací o účtu
    public void vypisInfo() {
        System.out.println("Účet: " + cisloUctu);
        System.out.println("Majitel: " + jmenoMajitele);
        System.out.println("Stav účtu: " + stavUctu + " Kč");
    }

    // Metoda pro vklad peněz
    public void vklad(double castka) {
        if (castka > 0) {
            stavUctu += castka;
            System.out.println(castka + " Kč připsáno na účet.");
        } else {
            System.out.println("Nelze vložit zápornou částku.");
        }
    }

    // Metoda pro výběr peněz
    public void vyber(double castka) {
        if (castka > 0 && stavUctu >= castka) {
            stavUctu -= castka;
            System.out.println(castka + " Kč vybráno z účtu.");
        } else {
            System.out.println("Nedostatečný stav účtu nebo záporná částka.");
        }
    }
}
