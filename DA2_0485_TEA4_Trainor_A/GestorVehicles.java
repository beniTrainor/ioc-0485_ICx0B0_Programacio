public class GestorVehicles {

    // Atributs
    private Vehicle[] vehicles;
    private int totalVehicles; 

    // Constants per identificar el tipus
    public static final int BEV = 1;
    public static final int PHEV = 2;

    // Constructor
    public GestorVehicles (int capacitat) {
        this.totalVehicles = capacitat;
        this.vehicles = new Vehicle[this.totalVehicles];
    }

    // Cerca el vehicle per matrícula i en cas de no trobar-lo retornat null
    public Vehicle getVehicle(String matricula) {
        Vehicle vehicleTrobat = null;
        for (int i = 0; i < this.totalVehicles; i++) {
            if (vehicles[i].getMatricula() == matricula) {
                vehicleTrobat = vehicles[i];
                break;
            }
        }
        return vehicleTrobat;
    }

    // Afegeix un vehicle al gestor si hi ha espai. Retorna cert si l'ha afegit i fals en cas contrari.                     
    public boolean afegir(Vehicle vehicle) {
        int indexLliure = -1;
        for (int i = 0; i < this.totalVehicles; i++) {
            if (vehicles[i] == null) {
                indexLliure = i;
                break;
            }
        }
        if (indexLliure != -1) {
            vehicles[indexLliure] = vehicle;
        }
        return indexLliure != -1;
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles
    public String obtenirLlistat() {
        String llistat = "";
        for (int i = 0; i < this.totalVehicles; i++) {
            if (vehicles[i] != null) {
                llistat += vehicles[i].toString() + "\n";
            }
        }
        return llistat;
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles d'un determinat tipus 
    // Si no hi ha vehicles d'un tipus retorna: No hi ha vehicles del tipus especificat.
    public String obtenirLlistatPerTipus(int tipus) {
        String llistat = "";
        for (int i = 0; i < this.totalVehicles; i++) {
            if ((tipus == BEV && vehicles[i] instanceof VehicleBEV) ||
                (tipus == PHEV && vehicles[i] instanceof VehiclePHEV)) {
                    llistat += vehicles[i].toString() + "\n";
            }
        }
        return llistat;
    }

    // Retorna cert si el vehicle existeix i en cas contrari retorna false
    public boolean vehicleExisteix(String matricula) {
       boolean existeix = false;
       for (int i = 0; i < this.totalVehicles; i++) {
            if (vehicles[i].getMatricula() == matricula) {
                existeix = true;
                break;
            }
       }
       return existeix;
    }

    // Retorna cert si hi ha espai per emmagatzemar més vehicle. Si el gestor està ple retorna false
    public boolean hiHaEspaiDisponible() {
        boolean hiHaEspai = false;
        for (int i = 0; i < this.totalVehicles; i++) {
            if (vehicles[i] == null) {
                hiHaEspai = true;
            }
        }
        return hiHaEspai;
    }

    // Mètode auxiliar per eliminar duplicats en un array de Strings
    // Aquest mètode us ajudarà a obtenir la quantitat de vehicles per marca
    public String[] eliminaDuplicats(String[] entrada) {
        String[] temp = new String[entrada.length];
        int unics = 0;

        for (int i = 0; i < entrada.length; i++) {
            boolean esDuplicat = false;
            for (int j = 0; j < unics; j++) {
                if (entrada[i] != null && entrada[i].equals(temp[j])) {
                    esDuplicat = true;
                }
            }
            if (!esDuplicat && entrada[i] != null) {
                temp[unics] = entrada[i];
                unics++;
            }
        }
        String[] result = new String[unics];
        for (int i = 0; i < unics; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    // Obtenir un llistat on informem de la quantitat de vehicles que hi ha de cada marca a cada tipus
    public String obtenirLlistatPerMarques() {
        String llistat = "";
        String[] marques = obtenirMarques();

        marques = eliminaDuplicats(marques);
        llistat += "Marca\tBEV\tPHEV\n";
        for (int i = 0; i < marques.length; i++) {
            llistat += obtenirLiniaPerMarca(marques[i]) + "\n";
        }
        return llistat;
    }

    private String[] obtenirMarques() {
        String[] marques = new String[this.totalVehicles];
        for (int i = 0; i < this.totalVehicles; i++) {
            if (vehicles[i] != null) {
                marques[i] = vehicles[i].getMarca();
            }
        }
        return marques;
    }

    private String obtenirLiniaPerMarca(String marca) {
        String linia = "";
        linia += marca + "\t";
        linia += Integer.toString(obtenirTotalPerMarcaYTipus(marca, BEV)) + "\t";
        linia += Integer.toString(obtenirTotalPerMarcaYTipus(marca, PHEV)) + "\t";
        return linia;
    }

    private int obtenirTotalPerMarcaYTipus(String marca, int tipus) {
        int total = 0;
        for (int i = 0; i < this.totalVehicles; i++) {
            if (vehicles[i] != null && vehicles[i].getMarca() == marca &&
                ((tipus == BEV && vehicles[i] instanceof VehicleBEV) ||
                (tipus == PHEV && vehicles[i] instanceof VehiclePHEV))) {
                total++;
            }
        }
        return total;
    }

}