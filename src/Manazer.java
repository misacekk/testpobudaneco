public class Manazer implements Zamestnanec{
    String jmeno;
    double zakladniPlatZaDen;
    double bonus;

    public Manazer(String jmeno, double zakladniPlatZaDen, double bonus) {
        this.jmeno = jmeno;
        this.zakladniPlatZaDen = zakladniPlatZaDen;
        this.bonus = bonus;
    }

    @Override
    public String getJmeno() {
        return jmeno;
    }

    @Override
    public double vypocetPlatu() {
        return zakladniPlatZaDen+bonus;
    }

    @Override
    public void tiskniDetaily() {
        System.out.println("Jméno: "+jmeno);
        System.out.println("Celkový denní plat: "+zakladniPlatZaDen+bonus);
    }


    @Override
    public String toString() {
        return "Jméno: "+jmeno+", Základní plat za den: "+zakladniPlatZaDen+", Bonus: "+bonus+", Měsíční plat: "+(zakladniPlatZaDen+bonus)*20;
    }

}
