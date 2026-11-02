import java.util.Scanner;

public class ElectroMove {
        public static void main(String[] args) {

                System.out.println("*** PROVES INTERACTIVES ***\n");

                System.out.println("*** CREACIÓ DE VEHICLE ***\n");
                System.out.print("Matrícula: ");
                String matricula = InputUtils.readLine();

                System.out.print("Marca: ");
                String marca = InputUtils.readLine();

                System.out.print("Model: ");
                String model = InputUtils.readLine();

                System.out.print("Autonomia (en km): ");
                int autonomia = InputUtils.readInt();

                System.out.print("Ubicació: \n");
                System.out.print("\tLatitud: ");
                double vLatitud = InputUtils.readReal(Coordenades.MIN_LAT, Coordenades.MAX_LAT);
                System.out.print("\tLongitud: ");
                double vLongitud = InputUtils.readReal(Coordenades.MIN_LONG, Coordenades.MAX_LONG);


                Vehicle v1 = new Vehicle(matricula, new Coordenades(vLatitud, vLongitud), marca, model, autonomia);
                System.out.println("\nEl vehicle " + v1.toString() + " ha estat creat.");

                InputUtils.readLine();

                System.out.println("*** CREACIÓ DE PUNT DE CÀRREGA ***\n");
                System.out.print("Identificador: ");
                String identificador = InputUtils.readLine();

                System.out.print("Potència (en kW): ");
                double potencia = InputUtils.readReal();

                System.out.println("\t1 - TYPE2\n\t2 - CCS\n\t3 - CHADEMO");
                System.out.print("Connector: ");
                int connector = InputUtils.readInt(1, 3);
                if (connector == InputUtils.ERROR_INT) {
                        System.err.println("\nError en la introducció de les dades.");
                        return;
                }

                System.out.println("Ubicació:");
                System.out.print("\tLatitud: ");
                double latitud = InputUtils.readReal(Coordenades.MIN_LAT, Coordenades.MAX_LAT);
                System.out.print("\tLongitud: ");
                double longitud = InputUtils.readReal(Coordenades.MIN_LONG, Coordenades.MAX_LONG);
                Coordenades c2 = new Coordenades(latitud, longitud);
                PuntCarrega pc1 = new PuntCarrega(identificador, c2, potencia, connector);

                System.out.println("\nEl punt de càrrega " + pc1.toString() +
                                " ha estat creat.\n");

                System.out.println("*** CREACIÓ DE PUNT DE CÀRREGA ***\n");
                System.out.print("Identificador: ");
                String identificador2 = InputUtils.readLine();

                System.out.print("Potència (en kW): ");
                double potencia2 = InputUtils.readReal();

                System.out.println("\t1 - TYPE2\n\t2 - CCS\n\t3 - CHADEMO");
                System.out.print("Connector: ");
                int connector2 = InputUtils.readInt(1, 3);
                if (connector == InputUtils.ERROR_INT) {
                        System.err.println("\nError en la introducció de les dades.");
                        return;
                }

                System.out.println("Ubicació:");
                System.out.print("\tLatitud: ");
                double latitud2 = InputUtils.readReal(Coordenades.MIN_LAT, Coordenades.MAX_LAT);
                System.out.print("\tLongitud: ");
                double longitud2 = InputUtils.readReal(Coordenades.MIN_LONG, Coordenades.MAX_LONG);
                Coordenades c3 = new Coordenades(latitud2, longitud2);
                PuntCarrega pc2 = new PuntCarrega(identificador2, c3, potencia2, connector2);

                System.out.println("\nEl punt de càrrega " + pc2.toString() + " ha estat creat.");

		// Gestió de la càrrega del vehicle

		// 1. Posar en marxa
		v1.engegar();
		System.out.println("\nL'estat del vehicle amb matrícula " + v1.getMatricula() + " és: " + v1.informacioEstat() + ".\n");

		// 2. Escollir el punt de càrrega més pròxim al vehicle
                PuntCarrega pcV1;
                if (v1.getUbicacio().distancia(pc1.getUbicacio()) < v1.getUbicacio().distancia(pc2.getUbicacio()))
                        pcV1 = pc1;
                else
                        pcV1 = pc2;

		// 3. Posar el vehicle en càrrega.
		v1.carregar();
		System.out.println(v1.toString());

		// 4. Posar el punt de càrrega en estat ocupat.
                pcV1.setEstat(PuntCarrega.OCUPAT);

                System.out.println("\nEl vehicle amb matrícula " + v1.getMatricula() + " es posa en càrrega al punt de càrrega " + pcV1.getIdentificador() + ".\n");
                System.out.println(pcV1.toString());

                System.out.println("\n*** FI PROVES INTERACTIVES ***\n");
                InputUtils.close();
        }

}
