class Producte {
    public String nom;
    public int quantitat;
    public float preuUnitari;

    Producte(String nom, int quantitat, float preuUnitari) {
        this.nom = nom;
        this.preuUnitari = preuUnitari;
        this.quantitat = quantitat;
    }

    public void valorarCistella(Producte[] cistella) {
        float importTotal = 0;
        float preuUnitariMesCar = 0;
        String nomProducteMesCar = "";

        for (int i = 0; i < cistella.length; i++) {
            if (cistella[i].preuUnitari > preuUnitariMesCar) {
                preuUnitariMesCar = cistella[i].preuUnitari;
                nomProducteMesCar = cistella[i].nom;
            }
            importTotal += cistella[i].preuUnitari * cistella[i].quantitat;
        }

        System.out.println("El preu total de la cistella és: " + String.format("%.2f", importTotal).replace(".", ","));
        System.out.println("El nom del producte més car és: " + nomProducteMesCar);
    }
}
