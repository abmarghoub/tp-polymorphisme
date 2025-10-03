package ex3;

public class Developpeur extends Personne {
    public Developpeur(String nom, double salaireBase, int anciennete) {
        super(nom, salaireBase, anciennete);
    }

    @Override
    public double calculerSalaire() {
        return salaireBase * (1.10 + 0.02 * anciennete);  
    }
}



