public class Persona {

    String nom;
    int edat;
    String adreca;

    public Persona (String nom, int edat, String adreca) {
        this.nom = nom;
        this.edat = edat;
        this.adreca = adreca;
    }

    public String presentacio() {
        return "Hola! Em dic " + this.nom + ", tinc " + this.edat + " anys i visc a " + this.adreca + ".";
    }

    public static void main(String args[]) {
        Persona p1 = new Persona("Joan", 21, "C/Major,20");
        System.out.println(p1.presentacio());

        Persona p2 = new Persona("Maria", 19, "C/de Dalt,113");
        System.out.println(p2.presentacio());
    }
}