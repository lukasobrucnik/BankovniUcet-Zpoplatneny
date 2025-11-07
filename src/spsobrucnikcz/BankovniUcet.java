package spsobrucnikcz;

public class BankovniUcet {

    // 🔒 Zapouzdřené atributy
    private final String cisloUctu;
    private String jmenoMajitele;
    protected double stavUctu; // protected = přístupný pro potomky

    // 🔧 Konstruktor – nový účet začíná s nulovým stavem
    public BankovniUcet(String cisloUctu, String jmenoMajitele) {
        this.cisloUctu = cisloUctu;
        this.jmenoMajitele = jmenoMajitele;
        this.stavUctu = 0.0;
    }

    // 💰 Vklad peněz
    public void vlozPenize(double castka) {
        if (castka > 0) {
            stavUctu += castka;
            System.out.println("Na účet bylo vloženo: " + castka + " Kč");
        } else {
            System.out.println("Částka pro vklad musí být kladná!");
        }
    }

    // 💸 Výběr peněz
    public void vyberPenize(double castka) {
        if (castka <= 0) {
            System.out.println("Částka pro výběr musí být kladná!");
        } else if (castka > stavUctu) {
            System.out.println("Nedostatek peněz na účtu!");
        } else {
            stavUctu -= castka;
            System.out.println("Z účtu bylo vybráno: " + castka + " Kč");
        }
    }

    // 📋 Výpis informací o účtu
    public void vypisInfo() {
        System.out.println("Číslo účtu: " + cisloUctu);
        System.out.println("Jméno majitele: " + jmenoMajitele);
        System.out.println("Stav účtu: " + stavUctu + " Kč");
    }

    // ✅ Gettery a Setter
    public String getCisloUctu() {
        return cisloUctu;
    }

    public String getJmenoMajitele() {
        return jmenoMajitele;
    }

    public double getStavUctu() {
        return stavUctu;
    }

    public void setJmenoMajitele(String noveJmeno) {
        this.jmenoMajitele = noveJmeno;
    }
}
