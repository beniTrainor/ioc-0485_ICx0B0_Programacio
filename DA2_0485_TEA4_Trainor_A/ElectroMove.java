public class ElectroMove {
	private static final int MAX_V = 20;
	private static final int MAX_PC = 10;

	public static void main(String[] args) {

		int opcio;

		// Creació del gestor de vehicles amb capacitat per a MAX_V elements
		GestorVehicles gestorV = new GestorVehicles(MAX_V);

		// Creació del gestor de ~vehicles~ punts de carrega amb capacitat per a MAX_PC elements
		GestorPuntsCarrega gestorPC = new GestorPuntsCarrega(MAX_PC);

		// inicialitzar les dades
		inicialitzar(gestorV, gestorPC);

		do {
			opcio = menu();
			switch (opcio) {
				case 1:
					System.out.println(gestorV.obtenirLlistat());
					break;
				case 2:
					System.out.println("Llista de vehicles 100% elèctrics:\n");
					System.out.println(gestorV.obtenirLlistatPerTipus(GestorVehicles.BEV));
					System.out.println("Llista de vehicles híbrids endollables:\n");
					System.out.println(gestorV.obtenirLlistatPerTipus(GestorVehicles.PHEV));
					break;
				case 3:
					System.out.println(gestorV.obtenirLlistatPerMarques());
					break;
				case 4:
					System.out.println(gestorPC.obtenirLlistat());
					break;
				case 5:
					posarEnCarrega(gestorV, gestorPC);
					break;
				case 6:
					altaVehicle(gestorV);
					break;
				case 7:
					System.out.println("\nSortint del programa...");
					break;
			}
		} while (opcio != 7);
		InputUtils.close();
	}

	public static void inicialitzar(GestorVehicles gestorV, GestorPuntsCarrega gestorPC) {

		// Creació dels 5 vehicles 100% elèctrics (BEV)
		VehicleBEV bev1 = new VehicleBEV("1234BBB", "BMW", "i4", 590, new Coordenades(41.3879, 2.1699),
				0.5, PuntCarrega.CCS);
		VehicleBEV bev2 = new VehicleBEV("5678CCC", "Hyundai", "Ioniq 5", 480, new Coordenades(41.3902, 2.1540),
				0.3, PuntCarrega.TYPE2);
		VehicleBEV bev3 = new VehicleBEV("9012DDD", "Kia", "EV6", 528, new Coordenades(41.4036, 2.1744),
				0.3, PuntCarrega.CCS);
		VehicleBEV bev4 = new VehicleBEV("3456EEE", "Volvo", "EX30", 475, new Coordenades(41.3809, 2.1228),
				0.4, PuntCarrega.CHADEMO);
		VehicleBEV bev5 = new VehicleBEV("7890FFF", "Nissan", "Leaf", 270, new Coordenades(41.3985, 2.1911),
				1.2, PuntCarrega.CHADEMO);

		// Creació dels 5 vehicles híbrids endollables (PHEV)
		VehiclePHEV phev1 = new VehiclePHEV("1111GGG", "BMW", "X5 xDrive50e", 100,
				new Coordenades(41.3701, 2.1400),
				25.7, 1.2);
		VehiclePHEV phev2 = new VehiclePHEV("2222HHH", "Hyundai", "Tucson PHEV", 62,
				new Coordenades(41.3650, 2.1310),
				13.8, 1.4);
		VehiclePHEV phev3 = new VehiclePHEV("3333III", "Kia", "Sportage PHEV", 70,
				new Coordenades(41.4110, 2.1600),
				13.8, 1.1);
		VehiclePHEV phev4 = new VehiclePHEV("4444JJJ", "Volvo", "XC60 Recharge", 78,
				new Coordenades(41.3820, 2.1780),
				18.8, 1.0);
		VehiclePHEV phev5 = new VehiclePHEV("5555KKK", "Kia", "Niro PHEV", 65, new Coordenades(41.3990, 0.6330),
				11.1,
				1.3);

		// Afegir els 10 vehicles al gestor
		gestorV.afegir(bev1);
		gestorV.afegir(bev2);
		gestorV.afegir(bev3);
		gestorV.afegir(bev4);
		gestorV.afegir(bev5);
		gestorV.afegir(phev1);
		gestorV.afegir(phev2);
		gestorV.afegir(phev3);
		gestorV.afegir(phev4);
		gestorV.afegir(phev5);

		// Creació dels 5 punts de càrrega
		PuntCarrega pc1 = new PuntCarrega("BCN-001", new Coordenades(41.4750, 2.1800),
				150.0, PuntCarrega.TYPE2);
		PuntCarrega pc2 = new PuntCarrega("BCN-002", new Coordenades(41.3000, 2.0500),
				150.0, PuntCarrega.CHADEMO);
		PuntCarrega pc3 = new PuntCarrega("GIR-001", new Coordenades(41.9900, 2.8000),
				100.0, PuntCarrega.CHADEMO);
		PuntCarrega pc4 = new PuntCarrega("TAR-001", new Coordenades(41.1200, 1.2200),
				100.0, PuntCarrega.CCS);
		PuntCarrega pc5 = new PuntCarrega("LLE-001", new Coordenades(41.6300, 0.6500),
				50.0, PuntCarrega.TYPE2);

		// Afegir els 5 punts de càrrega al gestor
		gestorPC.afegir(pc1);
		gestorPC.afegir(pc2);
		gestorPC.afegir(pc3);
		gestorPC.afegir(pc4);
		gestorPC.afegir(pc5);
	}

	public static int menu() {
		// Mostrar le menú per pantalla
		System.out.println("\n\n\t\t GESTIÓ MOBILITAT ELÈCTRICA");
		System.out.println("\n\n\t1. Mostrar vehicles");
		System.out.println("\t2. Mostrar vehicles per tipus");
		System.out.println("\t3. Mostrar vehicles per marca");
		System.out.println("\t4. Mostrar punts de càrrega");
		System.out.println("\t5. Posar en càrrega vehicle");
		System.out.println("\t6. Donar d'alta vehicle");
		System.out.println("\t7. Sortir");
		System.out.print("\n\t\tEscull una opció: ");
		// Llegir l'opció
		int opcio = InputUtils.readInt(1, 7);
		System.out.println();
		// Retornar l'opció
		return opcio;
	}


	public static void posarEnCarrega(GestorVehicles gestorV, GestorPuntsCarrega gestorPC) {
		System.out.print("Introdueix matrícula vehicle: ");
		String matricula = InputUtils.readLine();
		System.out.println();
		Vehicle vehicleTrobat = gestorV.getVehicle(matricula);
		if (vehicleTrobat != null) {
			Coordenades ubicacioVehicleTrobat = vehicleTrobat.getUbicacio();
			PuntCarrega pcMesProxim = gestorPC.getPuntCarregaLliureMesProxim(ubicacioVehicleTrobat);
			if (pcMesProxim != null) {
				vehicleTrobat.carregar();
				pcMesProxim.setEstat(PuntCarrega.OCUPAT);
				System.out.println("El vehicle s'està carregant al punt de càrrega " + pcMesProxim.getIdentificador());
			} else {
				System.out.println("No hi ha cap punt de càrrega lliure.");
			}
		} else {
			System.out.println("La matrícula del vehicle no existeix");
		}
	}

	public static void altaVehicle(GestorVehicles gestorV) {
		if (gestorV.hiHaEspaiDisponible()) {
			System.out.print("Matrícula: ");
			String matricula = InputUtils.readLine();
			if (gestorV.getVehicle(matricula) != null) {
				System.out.println();
				System.out.println("Aquesta matrícula ja existeix.");

			} else {
				Vehicle nouVehicle = creaVehicle(gestorV, matricula);
				if (nouVehicle != null) {
					gestorV.afegir(nouVehicle);
					System.out.println();
					System.out.println("El vehicle ha estat creat.");
				}
			}
		} else {
			System.out.println("No es poden registrar més vehicles.");
		}
	}

	private static Vehicle creaVehicle(GestorVehicles gestorV, String matricula) {
		Vehicle nouVehicle = null;

		System.out.print("Marca: ");
		String marca = InputUtils.readLine();
		System.out.print("Model: ");
		String model = InputUtils.readLine();
		System.out.print("Autonomia (en km): ");
		int autonomia = InputUtils.readInt();
		System.out.println("Ubicació:");
		System.out.print("\tLatitud: ");
		double latitud = InputUtils.readReal(Coordenades.MIN_LAT, Coordenades.MAX_LAT);
		System.out.print("\tLongitud: ");
		double longitud = InputUtils.readReal(Coordenades.MIN_LONG, Coordenades.MAX_LONG);
		System.out.print("Tipologia vehicle (1 - BEV | 2 - PHEV): ");
		int tipusVehicle = InputUtils.readInt(1, 2);
		if (tipusVehicle == GestorVehicles.BEV) {
			System.out.print("Temps de càrrega (en hores): ");
			double tempsCarrega = InputUtils.readReal();
			System.out.print("Tipus connector (1 - TYPE2 | 2 - CCS | 3 - CHADEMO): ");
			int tipusConnector = InputUtils.readInt(1, 3);
			nouVehicle = new VehicleBEV(matricula, marca, model, autonomia, new Coordenades(latitud, longitud),
				tempsCarrega, tipusConnector);
		} else if (tipusVehicle == GestorVehicles.PHEV) {
			System.out.print("Capacitat de la bateria (kWh): ");
			double capacitatBateria = InputUtils.readReal();
			System.out.print("Consum combustible (litres/100km): ");
			double consumCombustible = InputUtils.readReal();
			nouVehicle = new VehiclePHEV(matricula, marca, model, autonomia, new Coordenades(latitud, longitud),
				capacitatBateria, consumCombustible);
		}

		return nouVehicle;
	}

}
