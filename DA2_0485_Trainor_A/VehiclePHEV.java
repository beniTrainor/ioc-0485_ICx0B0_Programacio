public class VehiclePHEV extends Vehicle {

    // atributs
    private double capacitatBateria;
    private double consumCombustible;

    // constructor 
    public VehiclePHEV(double capacitatBateria, double consumCombustible) {
        super();
        this.capacitatBateria = capacitatBateria;
        this.consumCombustible = consumCombustible;
    }

    // getters i setters
    public double getCapacitatBateria() {
        return this.capacitatBateria;
    }
    public void setCapacitatBateria(double capacitatBateria) {
        this.capacitatBateria = capacitatBateria;
    }
    public double getConsumCombustible() {
        return this.consumCombustible;
    }
    public void setConsumCombustible(double consumCombustible) {
        this.consumCombustible = consumCombustible;
    }

    // toString
    @Override
    public String toString() {
        return "{" + super.getMatricula() + ", " + super.getMarca()
            + ", " + super.getModel() + ",  " + super.getPercentatge()
            + "%, " + super.getAutonomia() + " km, " + super.informacioEstat()
            + ", " + super.getUbicacio().toString()
            + this.getCapacitatBateria() + " kWh, " + this.consumCombustible()
            + "}";
    }

}
