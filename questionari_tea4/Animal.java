public class Animal {
    protected String nom;

    public Animal (String nom) {
        this.nom = nom;
    }

    static public void inventari(Animal[] animals) {
        for (int i = 0; i < animals.length; i++) {
            System.out.print((i + 1) + ": ");

            if (animals[i] instanceof Mascota) {
                System.out.println(animals[i].nom + " és un " + animals[i].getClass().getSimpleName());
            } else {
                System.out.println("Compte! Tenim un bitxo a la botiga que es diu " + animals[i].nom);
            }
        }
    }

    public static void main(String[] args) {
        Animal[] llistaAnimals1 = { new Gat("Doraemon"), new Gos("Snoopy") };
        inventari(llistaAnimals1);
        System.out.println();
        Animal[] llistaAnimals2 = { new Periquito("Tamudo"),
                           new Peix("Dori"),
                           new Animal("Bobby") };
        inventari(llistaAnimals2);
    }
}
