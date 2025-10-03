package ex3;

import java.util.*;



public class TestPersonnes {
    public static void main(String[] args) {
        List<Personne> equipe = new ArrayList<>();
        equipe.add(new Developpeur("Ali", 2000, 3));   
        equipe.add(new Manager("Hamid", 3000, 5));      
        equipe.add(new Interne("Sara", 1500, 1));       
        equipe.add(new Developpeur("Hanane", 2200, 2));
        Utils.listerPersonnes(equipe);
        Utils.ajouterDeveloppeur(equipe, new Developpeur("Yassine", 2500, 1));

        System.out.println("\nAprès ajout d’un nouveau développeur :");
        Utils.listerPersonnes(equipe);
    }
}

