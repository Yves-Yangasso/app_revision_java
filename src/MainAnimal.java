import java.util.ArrayList;
import java.util.Scanner;

public class MainAnimal {
    public static void main(String[] args) {
        ArrayList<Animal> animals = new ArrayList<Animal>();

        animals.add(new Animal("Alex", "Chien", 18));
        animals.add(new Animal("Toby", "Chien", 10));
        animals.add(new Animal("Toto", "Chat", 15));
        animals.add(new Animal("Titi", "Chat", 9));

        System.out.println("Afficher tous les animaux");

        for (Object o : animals) {
            System.out.println(o.toString());
        }

        System.out.println("l'animal le plus âgé");

        Animal plusAge = new Animal();

        int cpt = 1;

        int sommeAge = 0;

        double moyenneAge;

        for (Animal o : animals) {
            if (cpt == 1) {
                plusAge = o;
            }else{
               if(o.getAge() > plusAge.getAge()){
                   plusAge = o;
               }
            }
            cpt++;
            sommeAge+=o.getAge();
        }

        moyenneAge = sommeAge/animals.size();

        System.out.println(plusAge);

        System.out.println("Moyenne age : " + moyenneAge);

        Scanner sc = new Scanner(System.in);

        System.out.println("Veuillez choisir un type particulier");
        String nomType = sc.nextLine();

        for (Animal o : animals) {
            if (o.getType().equals(nomType)) {
                System.out.println(o.toString());
            }
        }

    }
}
