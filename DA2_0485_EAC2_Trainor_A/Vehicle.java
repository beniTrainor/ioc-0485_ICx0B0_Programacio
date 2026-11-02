public class Vehicle {

    // declaració de les constants

    public static final int ATURAT = 1;
    public static final int EN_MOVIMENT = 2;
    public static final int EN_CARREGA = 3;

    // el valor d'aquest atribut és el mateix per a tots els objectes
    private static int numVehiclesGestionats = 0;

    // atributs

    private String matricula;
    private String marca;
    private String model;
    private int percentatge;
    private int autonomia;
    private int estat;
    private Coordenades ubicacio;


    // Constructors

    Vehicle(String matricula, Coordenades ubicacio, String marca, String model, int autonomia) {
        this.matricula = matricula;
        this.ubicacio = new Coordenades(ubicacio.getLatitud(), ubicacio.getLongitud());
        this.marca = marca;
        this.model = model;
        this.percentatge = 100;
        this.autonomia = autonomia;
        this.estat = ATURAT;
        numVehiclesGestionats++;
    }

    // getters i setters

    public String getMatricula() {
        return this.matricula;
    }

    public Coordenades getUbicacio() {
        return this.ubicacio;
    }

    public String getMarca() {
        return this.marca;
    }

    public String getModel() {
        return this.model;
    }

    public int getPercentatge() {
        return this.percentatge;
    }

    public int getAutonomia() {
        return this.autonomia;
    }

    public int getEstat() {
        return this.estat;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setUbicacio(Coordenades ubicacio) {
        this.ubicacio = ubicacio;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setPercentatge(int percentatge) {
        this.percentatge = percentatge;
    }

    public void setAutonomia(int autonomia) {
        this.autonomia = autonomia;
    }

    public void setEstat(int estat) {
        this.estat = estat;
    }

    // mètodes instància

    public void engegar() {
        this.estat = EN_MOVIMENT;
    }

    public void aturar() {
        this.estat = ATURAT;
    }

    public void carregar() {
        this.estat = EN_CARREGA;
    }

    public String informacioEstat() {
        switch (this.estat) {
            case ATURAT:
                return "ATURAT";
            case EN_MOVIMENT:
                return "EN_MOVIMENT";
            case EN_CARREGA:
                return "EN_CARREGA";
            default:
                return "";
        }
    }

    // mètodes estàtics

    public static int getNumVehiclesGestionats() {
        return numVehiclesGestionats;
    }

    // toString()
    @Override
    public String toString() {
        return "{Matrícula: " + this.matricula + ", Marca: " + this.marca
                + ", Model: " + this.model + ", Percentatge bateria: " + this.percentatge
                + "%, Autonomia: " + this.autonomia + " km, Estat: " + this.informacioEstat()
                + ", Ubicació: " + this.ubicacio.toString() + "}";
    }
}
