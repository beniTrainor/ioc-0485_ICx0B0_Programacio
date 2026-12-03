public class GestorPuntsCarrega {
    private PuntCarrega[] puntsCarrega;
    private int totalPuntsCarrega;

    // Constructor
    public GestorPuntsCarrega(int capacitat) {
        this.totalPuntsCarrega = 0;
        this.puntsCarrega = new PuntCarrega[capacitat];
    }

    // Afegeix un punt de càrrega al gestor si hi ha espai. Retorna cert si l'ha afegit i fals en cas contrari. 
    public boolean afegir(PuntCarrega puntCarrega) {
        boolean haAfegit = false;
        for (int i = 0; i <= this.totalPuntsCarrega; i++) {
            if (puntsCarrega[i] == null) {
                puntsCarrega[i] = puntCarrega;
                haAfegit = true;
                totalPuntsCarrega++;
                break;
            }
        }
        return haAfegit;
    }

    // Retorna un cadena de caràcters amb la informació de tots els punts de càrrega
    public String obtenirLlistat() {
        String llistat = "";
        for (int i = 0; i < this.totalPuntsCarrega; i++) {
            if (puntsCarrega[i] != null) {
                llistat += puntsCarrega[i].toString() + "\n";
            }
        }
        return llistat;
    }

    // Retorna el punt de càrrega lliure més pròxim a lea coordenades passades per
    // paràmetre. Si no hi ha cap punt lliure retornar null
    public PuntCarrega getPuntCarregaLliureMesProxim(Coordenades c) {
        PuntCarrega pcMesProxim = null;
        double distanciaMinima = Double.MAX_VALUE;
        for (int i = 0; i < this.totalPuntsCarrega; i++) {
            double distancia = puntsCarrega[i].getUbicacio().distancia(c);
            if (distancia < distanciaMinima) {
                distanciaMinima = distancia;
                if (puntsCarrega[i].getEstat() == PuntCarrega.DISPONIBLE) {
                    pcMesProxim = puntsCarrega[i];
                }
            }
        }
        return pcMesProxim;
    }

}
