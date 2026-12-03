public class VehicleBEV extends Vehicle {

    // atributs
    private double tempsCarrega;
    private int tipusConnector;


    // constructor 
    public VehicleBEV(String matricula, String marca, String model, int autonomia, Coordenades ubicacio,
        double tempsCarrega, int tipusConnector) {
        super(matricula, marca, model, autonomia, ubicacio);
        this.tempsCarrega = tempsCarrega;
        this.tipusConnector = tipusConnector;
    }

    // getters i setters
    public double getTempsCarrega() {
        return this.tempsCarrega;
    }
    public void setTempsCarrega(double tempsCarrega) {
        this.tempsCarrega = tempsCarrega;
    }
    public int getTipusConnector() {
        return this.tipusConnector;
    }
    public void setTipusConnector(int tipusConnector) {
        this.tipusConnector = tipusConnector;
    }

    // mètode instància
    public String informacioConnector() {
        String connector;
        switch (this.tipusConnector) {
            case PuntCarrega.TYPE2:
                connector = "TYPE2";
                break;
            case PuntCarrega.CCS:
                connector = "CCS";
                break;
            default:
                connector = "CHADEMO";
        }
        return connector;
    }

    // toString
    @Override
    public String toString() {
        return "{" + super.getMatricula() + ", " + super.getMarca()
            + ", " + super.getModel() + ",  " + super.getPercentatge()
            + "%, " + super.getAutonomia() + " km, " + super.informacioEstat()
            + ", " + super.getUbicacio().toString()
            + ", " + this.getTempsCarrega() + " hores, " + this.informacioConnector()
            + "}";
    }
}
