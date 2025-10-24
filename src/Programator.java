public class Programator implements Zamestnanec{
    String jmeno;
    double hodinovaMzda;
    int pocetOdpracovanychHodin;

    public Programator(String jmeno, double hodinovaMzda, int pocetOdpracovanychHodin) {
        this.jmeno = jmeno;
        this.hodinovaMzda = hodinovaMzda;
        this.pocetOdpracovanychHodin = pocetOdpracovanychHodin;
    }

    @Override
    public String getJmeno() {
        return jmeno;
    }

    @Override
    public double vypocetPlatu() {
        return hodinovaMzda*pocetOdpracovanychHodin;
    }

    @Override
    public void tiskniDetaily() {
        System.out.println("Jméno: "+jmeno);
        System.out.println("Celkový plat: "+hodinovaMzda*pocetOdpracovanychHodin);
    }

    @Override
    public String toString() {
        return "Jméno: "+jmeno+", Hodinová mzda: "+hodinovaMzda+", Počet odpracovaných hodin: "+pocetOdpracovanychHodin+", Měsíční plat: "+(hodinovaMzda*8)*20;
    }

}
