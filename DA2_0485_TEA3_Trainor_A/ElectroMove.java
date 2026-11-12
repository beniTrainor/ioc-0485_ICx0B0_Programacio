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
                System.out.println("\n\tGESTIÓ MOBILITAT ELÈCTRICA\n");
                System.out.println("1. Mostrar vehicles");
                System.out.println("2. Mostrar punts de càrrega");
                System.out.println("3. Posar en càrrega vehicle");
                System.out.println("4. Donar d'alta vehicle");
                System.out.println("5. Sortir");
                System.out.print("\n\tEscull una opció: ");
		opcio = InputUtils.readInt(1, 5);

                switch (opcio) {
                        case 1:
                        // PENDENT: mostrar el llistat de vehicles
                                for (int i = 0; i < vehicles.length; i++) {
                                        if (vehicles[i] != null)
                                                System.out.println(vehicles[i].toString());
                                }
                                break;
                        case 2:
                        // PENDENT: mostrar el llistat dels punts de càrrega
                                for (int i = 0; i < puntsCarrega.length; i++) {
                                        if (puntsCarrega[i] != null)
                                                System.out.println(puntsCarrega[i].toString());
                                }

                        case 3:
                        // PENDENT: gestionar la càrrega del cotxe (TREBALL EN EQUIP)
                                bool haEstatTrobada = false;
                                String matriculaIntroduida = InputUtils.readLine();
                                for (int i = 0; i < vehicles.length; i++) {
                                        if (vehicles[i].getMatricula().equals(matriculaIntroduida)) {
                                                haEstatTrobada = true;
                                                 // 1. Obtenir el punt de càrrega lliure que es troba més a prop del vehicle.
                                                int minimaDistancia = 1_000_000_000;
                                                PuntCarrega pcProper;
                                                for (int j = 0; j < puntsCarrega.length; j++) {
                                                        double distanciaVehiclePuntCarrega = vehicles[i].getUbicacio().distancia(puntsCarrega[j].getUbicacio());
                                                        if (distanciaVehiclePuntCarrega < minimaDistancia) {
                                                                minimaDistancia = distanciaVehiclePuntCarrega;
                                                                pcProper = puntsCarrega[j];
                                                        }
                                                }
                                                // Si existeix un punt de càrrega lliure, cal seguir els següents passos:
                                                if (pcProper != null) {
                                                        // 1. Canviar l’estat del vehicle per indicar que s’està carregant.
                                                        vehicles[i].carregar();
                                                        // 2. Canviar l’estat del punt de càrrega seleccionat a ocupat.
                                                        pcProper.setEstat(PuntCarrega.OCUPAT);
                                                        // 3. Mostrar un missatge indicant que el vehicle s’està carregant i especificar l’identificador del
                                                        // punt de càrrega assignat.
                                                        System.out.println("");
                                                } else {
                                                        // Si no hi ha cap punt de càrrega lliure, cal mostrar un missatge d’error i no iniciar la càrrega.
                                                }
                                        }
                                }
                                if (!haEstatTrobada) {
                                        System.out.println("La matrícula del vehicle no existeix");
                                }
                                break;

                        case 4:
                        // PENDENT: gestionar l'alta de vehicle

                        case 5:
                        // PENDENT: gestionar la finalització del programa
                }
        } while (opcio != 5);
        InputUtils.close();
    }
}
