package ex3;

import java.util.List;

public class Utils {
    
    public static void listerPersonnes(List<? extends Personne> personnes) {
        for (Personne p : personnes) {
            p.affiche();
        }
    }
    static void ajouterDeveloppeur(List<? super Developpeur> personnes, Developpeur dev) {
        personnes.add(dev);
    }
}