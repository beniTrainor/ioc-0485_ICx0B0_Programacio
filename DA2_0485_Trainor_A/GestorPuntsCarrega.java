public class GestorPuntsCarrega {
    private PuntCarrega[] puntsCarrega;
    private int totalPuntsCarrega;

    // Constructor
    public GestorPuntsCarrega(int capacitat) {
        this.totalPuntsCarrega = capacitat;
    }

    // Afegeix un punt de càrrega al gestor si hi ha espai. Retorna cert si l'ha afegit i fals en cas contrari. 
    public boolean afegir(PuntCarrega puntCarrega) {
        boolean hiHaEspai = false;
        return hiHaEspai;
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles
    public String obtenirLlistat() {
        String llistat = "";
        return llistat;
    }

    // Retorna el punt de càrrega lliure més pròxim a lea coordenades passades per
    // paràmetre. Si no hi ha cap punt lliure retornar null
    public PuntCarrega getPuntCarregaLliureMesProxim(Coordenades c) {
        return this.puntsCarrega[0];
    }

}
