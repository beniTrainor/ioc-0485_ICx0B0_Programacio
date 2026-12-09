public class Treballador {
    protected String nom;
    protected int edat;
    protected String numSegSocial;

    Treballador(String nom, int edat, String numSegSocial) {
       this.nom = nom;
       this.edat = edat;
       this.numSegSocial = numSegSocial;
    }
    public String dadesTreballador() {
        return "Nom: " + nom + " - Edat: " + edat + " - NumSegSocial: " + numSegSocial;
    }
}
