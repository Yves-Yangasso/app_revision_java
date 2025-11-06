import java.util.ArrayList;
import java.util.Scanner;

public class MainEtudiant {
    public static void main(String[] args) {
        ArrayList<Etudiant> etudiants = new ArrayList<Etudiant>();

        etudiants.add(new Etudiant("titi", "titi", 14));
        etudiants.add(new Etudiant("tata", "tata", 15));
        etudiants.add(new Etudiant("toto", "toto", 16));
        etudiants.add(new Etudiant("nana", "nana", 17));
        etudiants.add(new Etudiant("mama", "mama", 18));

        System.out.println("Tous les etuidants");
        for (Etudiant etudiant : etudiants) {
            System.out.println(etudiant.toString());
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Veuillez choisir un nom");
        String nom = sc.nextLine();

        double sommeNote = 0;

        for (Etudiant etudiant : etudiants) {
            if (etudiant.getNom().equals(nom)) {
                System.out.println(etudiant.toString());
            }
            sommeNote += etudiant.getNote();
        }

        System.out.println("Afficher tous les noms des étudiants en majuscules");

        for (Etudiant etudiant : etudiants) {
            System.out.println(etudiant.toString().toUpperCase());
        }

        System.out.println("Trier les étudiants par nom ");

        int cpt = 0;
        Etudiant etudiant_trie = new Etudiant();

        for(int i = 0; i<etudiants.size(); i++){
            for(int j = i + 1; j<etudiants.size(); j++){
                if(etudiants.get(i).getNom().compareTo(etudiants.get(j).getNom()) > 0){
                    etudiant_trie = etudiants.get(i);
                    etudiants.set(i, etudiants.get(j));
                    etudiants.set(j, etudiant_trie);
                }
            }
        }

        for (Etudiant etudiant : etudiants) {
            System.out.println(etudiant.toString());
        }

        System.out.println("la note moyenne des étudiants ");
        double noteMoyenne = sommeNote / etudiants.size();

        System.out.println("Moyenne : "+ noteMoyenne);

    }
}
