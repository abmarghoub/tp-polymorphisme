package ex1;

public class Forme implements Comparable<Forme> {
    protected String couleur;

    public Forme(String couleur) {
        this.couleur = couleur;
    }

    public void dessiner() {
        System.out.println("Dessiner une forme de couleur " + couleur);
    }
    
    public double aire() {
        return 0.0;
    }
    
    @Override
    public int compareTo(Forme autre) {
        return Double.compare(this.aire(), autre.aire());
    }
}
