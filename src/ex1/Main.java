package ex1;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        
        Forme[] formes = new Forme[] {
            new Cercle("Rouge",   5.0),
            new Rectangle("Bleu", 4.0, 3.0),
            new Triangle("Vert",  6.0, 2.5),
            new Forme("Noir"), 
            new Carre("Jaune", 4.0),
        };
        for (Forme f : formes) {
            f.dessiner();  
        }
        
        
            System.out.println("=== Avant tri ===");
            for (Forme f : formes) {
                f.dessiner();  
                System.out.println("Aire = " + f.aire());
            }

            Arrays.sort(formes);

            System.out.println("\n=== Après tri par aire ===");
            for (Forme f : formes) {
                f.dessiner();  
                System.out.println("Aire = " + f.aire());
            }
    }
}


