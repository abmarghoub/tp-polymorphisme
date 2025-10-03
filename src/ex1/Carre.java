package ex1;

public class Carre extends Rectangle {
    public Carre(String couleur, double cote) {
        super(couleur, cote, cote);
    }

    @Override
    public void dessiner() {
        System.out.println("Dessiner un carré de couleur " 
            + couleur + ", côté=" + super.aire() / cote()); 
    }
    
    private double cote() {
        return Math.sqrt(super.aire());
    }
}
