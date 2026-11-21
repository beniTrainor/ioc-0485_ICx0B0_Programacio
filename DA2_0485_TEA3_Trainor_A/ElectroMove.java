public class ElectroMove {

    private static final int MAX_V = 8;
    private static final int MAX_PC = 5;

    public static void main(String[] args) {

        // Declaració de les variables
        Vehicle[] vehicles = new Vehicle[MAX_V];
        PuntCarrega[] puntsCarrega = new PuntCarrega[MAX_PC];
        double distancia[] = new double[MAX_PC];
        int opcio = 0;

        // Inicialització array de vehicles
        vehicles[0] = new Vehicle("1234ABC", "Tesla", "Model 3", 513,
                new Coordenades(41.3851, 2.1734));
        vehicles[1] = new Vehicle("2345BCD", "Hyundai", "Kona Electric", 484,
                new Coordenades(41.6176, 0.6200));
        vehicles[2] = new Vehicle("3456CDE", "Kia", "EV3", 605,
                new Coordenades(41.9794, 2.8214));
        vehicles[3] = new Vehicle("4567DEF", "Renault", "Megane E-Tech", 468,
                new Coordenades(41.1189, 1.2445));
        vehicles[4] = new Vehicle("5678EFG", "Peugeot", "E-208", 400,
                new Coordenades(41.5463, 2.1086));
        vehicles[5] = new Vehicle("6789FGH", "Hyundai", "IONIQ 5", 540,
                new Coordenades(41.9301, 2.2549));
        vehicles[6] = null;
        vehicles[7] = null;

        // Inicialització array de punts de càrrega
        puntsCarrega[0] = new PuntCarrega("BCN-001", new Coordenades(41.4750, 2.1800),
                150.0, PuntCarrega.TYPE2);
        puntsCarrega[1] = new PuntCarrega("BCN-002", new Coordenades(41.3000, 2.0500),
                150.0, PuntCarrega.CHADEMO);
        puntsCarrega[2] = new PuntCarrega("GIR-001", new Coordenades(41.9900, 2.8000),
                100.0, PuntCarrega.CHADEMO);
        puntsCarrega[3] = new PuntCarrega("TAR-001", new Coordenades(41.1200, 1.2200),
                100.0, PuntCarrega.CCS);
        puntsCarrega[4] = new PuntCarrega("LLE-001", new Coordenades(41.6300, 0.6500),
                50.0, PuntCarrega.TYPE2);

        do {
                System.out.println("\n\t\tGESTIÓ MOBILITAT ELÈCTRICA\n");
                System.out.println("\t1. Mostrar vehicles");
                System.out.println("\t2. Mostrar punts de càrrega");
                System.out.println("\t3. Posar en càrrega vehicle");
                System.out.println("\t4. Donar d'alta vehicle");
                System.out.println("\t5. Sortir");
                System.out.print("\n\t\tEscull una opció: ");
		opcio = InputUtils.readInt(1, 5);

                switch (opcio) {
                        case 1:
                                System.out.println("");
                                for (int i = 0; i < vehicles.length; i++) {
                                        if (vehicles[i] != null)
                                                System.out.println(vehicles[i].toString());
                                }
                                break;
                        case 2:
                                System.out.println("");
                                for (int i = 0; i < puntsCarrega.length; i++) {
                                        if (puntsCarrega[i] != null)
                                                System.out.println(puntsCarrega[i].toString());
                                }
				break;
                        case 3:
                                System.out.print("\nIntrodueix matrícula vehicle: ");
                                String matricula = InputUtils.readLine();
                                Vehicle vehicleTrobat = null;
                                for (int i = 0; i < vehicles.length; i++) {
                                        if (vehicles[i] != null && vehicles[i].getMatricula().equals(matricula)) {
                                                vehicleTrobat = vehicles[i];
                                                break;
                                        }
                                }
                                if (vehicleTrobat == null) {
                                        System.err.println("\nLa matrícula del vehicle no existeix");
                                        break;
                                }
                                double distanciaMinima = Double.MAX_VALUE;
                                PuntCarrega puntCarregaProxim = null;
                                // 1. Obtenir el punt de càrrega lliure que es troba més a prop del vehicle.
                                for (int i = 0; i < puntsCarrega.length; i++) {
                                        if (puntsCarrega[i].getEstat() == PuntCarrega.DISPONIBLE) {
                                                distancia[i] = vehicleTrobat.getUbicacio().distancia(puntsCarrega[i].getUbicacio());
                                                if (distancia[i] < distanciaMinima) {
                                                        distanciaMinima = distancia[i];
                                                        puntCarregaProxim = puntsCarrega[i];
                                                }
                                        }
                                }
                                if (puntCarregaProxim == null) {
                                        System.err.println("\nNo hi ha cap punt de càrrega lliure.");
                                        break;
                                } else {
                                        // 3. Mostrar un missatge indicant que el vehicle s’està carregant i especificar
                                        // l’identificador del del punt de càrrega assignat.
                                        System.out.println("\nEl vehicle s'està carregant al punt de càrrega " + puntCarregaProxim.getIdentificador());
                                }
                                // 1. Canviar l’estat del vehicle per indicar que s’està carregant.
                                vehicleTrobat.carregar();
                                // 2. Canviar l’estat del punt de càrrega seleccionat a ocupat.
                                puntCarregaProxim.setEstat(PuntCarrega.OCUPAT);
                        case 4:
                        // PENDENT: gestionar l'alta de vehicle
                                System.out.println("");
                                int index_lliure = vehicles.length;
                                for (int i = 0; i < vehicles.length; i++) {
                                        if (vehicles[i] == null) {
                                                index_lliure = i;
                                                break;
                                        }
                                }
                                if (index_lliure < vehicles.length) {
                                        // Demanar
                                        System.out.print("Matrícula: ");
                                        String novaMatricula = InputUtils.readLine();
                                        boolean vehicleExisteix = false;
                                        for (int i = 0; i < vehicles.length; i++) {
                                                if (vehicles[i] != null && vehicles[i].getMatricula().equals(novaMatricula)) {
                                                        vehicleExisteix = true;
                                                        break;
                                                }
                                        }
                                        if (!vehicleExisteix) {
                                                System.out.print("Marca: ");
                                                String marca = InputUtils.readLine();
                                                System.out.print("Model: ");
                                                String model = InputUtils.readLine();
                                                System.out.print("Autonomia (en km): ");
                                                int autonomia = InputUtils.readInt();
                                                System.out.println("Ubicació:");
                                                System.out.print("\tLatitud: ");
						double latitud = InputUtils.readReal();
                                                if (latitud < Coordenades.MIN_LAT || latitud > Coordenades.MAX_LAT) {
                                                        System.err.println("S'ha superat el límit permès de latitud.");
                                                        break;
                                                }
                                                System.out.print("\tLongitud: ");
						double longitud = InputUtils.readReal();
                                                if (longitud < Coordenades.MIN_LONG || longitud > Coordenades.MAX_LONG) {
                                                        System.err.println("S'ha superat el límit permès de longitud.");
                                                        break;
                                                }
                                                vehicles[index_lliure] = new Vehicle(novaMatricula, marca, model, autonomia, new Coordenades(latitud, longitud));
                                                System.out.println("\nEl vehicle ha estat creat.");
                                        } else {
                                                System.err.println("\nAquesta matrícula ja existeix.");
                                        }
                                } else {
                                        System.err.println("\nNo es poden registrar més vehicles.");
                                }
                        case 5:
                                System.out.println("\n\nSortint del programa...");
                }
        } while (opcio != 5);
        InputUtils.close();
    }
}
