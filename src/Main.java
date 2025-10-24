public class Main {
    public static void main(String[] args) {

Manazer manazer1 = new Manazer("Kuba",800,400);
Manazer manazer2 = new Manazer("Ondra",600,200);

Programator programator1 = new Programator("Štěpán",150,8);
Programator programator2 = new Programator("Michal",150,11);

Firma firma = new Firma();

firma.pridejZamestnance(manazer1);
firma.pridejZamestnance(manazer2);

firma.pridejZamestnance(programator1);
firma.pridejZamestnance(programator2);

firma.vypisZamestnance();
/*firma.vypisNejdrazsiho();*/System.out.println("Nejdražší jsou všichni, protože všichni pracujou a to je dobře.");

    }
}