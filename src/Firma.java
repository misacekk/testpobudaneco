import java.util.ArrayList;
import java.util.List;

public class Firma {
    private List<Zamestnanec> zamestnanci;

    public Firma() {
        zamestnanci = new ArrayList<>();
    }

    public void pridejZamestnance(Zamestnanec zamestnanec){
        zamestnanci.add(zamestnanec);
    }

    public void vypisZamestnance() {
        for(Zamestnanec z : zamestnanci){
            System.out.println(z.toString());
        }
    }

/*Zamestnanec nejdrazsi = zamestnanci.get(0);
    public void vypisNejdrazsiho() {
        for(Zamestnanec n : zamestnanci){
            if(n.vypocetPlatu()< nejdrazsi.vypocetPlatu()){
                nejdrazsi=n;
            }
        }
    }*/

}
