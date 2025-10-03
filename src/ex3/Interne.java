package ex3;

public class Interne extends Personne {
    public Interne(String nom, double salaireBase, int anciennete) {
        super(nom, salaireBase, anciennete);
    }

    @Override
    public double calculerSalaire() {
        return salaireBase; 
    }
}
