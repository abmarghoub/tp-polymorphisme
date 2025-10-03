package ex3;

public class Manager extends Personne {
    public Manager(String nom, double salaireBase, int anciennete) {
        super(nom, salaireBase, anciennete);
    }

    @Override
    public double calculerSalaire() {
        return salaireBase * (1.30 + 0.03 * anciennete);  
    }
}

