public class Animal {

    private String nom;
    private String type;
    private int age;

    public Animal() {
    }

    public Animal(String nom, String type, int age) {
        this.nom = nom;
        this.type = type;
        this.age = age;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    @Override
    public String toString() {
        return "Animal{" +
                "nom='" + nom + '\'' +
                ", type='" + type + '\'' +
                ", age=" + age +
                '}';
    }
}
