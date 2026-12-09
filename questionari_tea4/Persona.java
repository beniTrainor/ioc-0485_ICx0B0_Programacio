public class Persona {

    private String nom;
    private int edat;
    private String adreca;

    public Persona (String nom, int edat, String adreca) {
        this.nom = nom;
        this.edat = edat;
        this.adreca = adreca;
    }

    public Persona (String nom) {
        this(nom, 20, "Carrer Desconegut, s/n");
    }

    public Persona (String nom, int edat) {
        this(nom, edat, "Carrer Desconegut, s/n");
    }

    public Persona (String nom, String adreca) {
        this(nom, 20, adreca);
    }

    public void setEdat(int edat) {
        this.edat = edat;
    }

    public void setAdreca(String adreca) {
        this.adreca = adreca;
    }

    public String getNom() {
        return this.nom;
    }

    public int getEdat() {
        return this.edat;
    }

    public String getAdreca() {
        return this.adreca;
    }

    public String presentacio() {
        return "Hola! Em dic " + this.nom + ", tinc " + this.edat + " anys i visc a " + this.adreca + ".";
    }

    public static void main(String args[]) {
        Persona p1 = new Persona("Joan", "C/Major,20");
        System.out.println(p1.presentacio());
        p1.setEdat(25);
        System.out.println(p1.presentacio());

        Persona p2 = new Persona("Maria", 19);
        System.out.println(p2.presentacio());
        p2.setAdreca("Av.Diagonal,444");
        System.out.println(p2.presentacio());
    }
}
