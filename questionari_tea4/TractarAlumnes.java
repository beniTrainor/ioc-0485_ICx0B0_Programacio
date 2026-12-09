public class TractarAlumnes {

    public TractarAlumnes() {
        Scanner scan = new Scanner(System.in);
        int totalAlumnes = scan.nextInt();

        int edatMesGran = Integer.MIN_VALUE;
        int edatMesJove = Integer.MAX_VALUE;

        Alumne alumneGran = null;
        Alumne alumneJove = null;

        for (int i = 0; i < totalAlumnes; i++) {
            String nom = scan.next();
            int edat = scan.nextInt();
            int anyMatricula = scan.nextInt();
            String curs = scan.nextLine();

            Alumne alumne = new Alumne(nom, edat, anyMatricula, curs);

            if (edat > edatMesGran) {
                edatMesGran = edat;
                alumneGran = alumne;
            } else if (edat == edatMesGran && alumneGran != null) {
                if (alumne.anyMatricula < alumneGran.anyMatricula) {
                    alumneGran = alumne;
                }
            }

            if (edat < edatMesJove) {
                edatMesJove = edat;
                alumneJove = alumne;
            } else if (edat == edatMesJove && alumneJove != null) {
                if (alumne.anyMatricula < alumneGran.anyMatricula) {
                    alumneGran = alumne;
                }
            }
        }

        if (alumneGran != null) {
            System.out.println(alumneGran.infoAlumne());
        }

        if (alumneJove != null) {
            System.out.println(alumneJove.infoAlumne());
        }
    }
}

class Alumne {

    protected String nom;
    protected int edat;
    protected int anyMatricula;
    protected String curs;

    public Alumne(String nom, int edat, int anyMatricula, String curs) {
        this.nom = nom;
        this.edat = edat;
        this.anyMatricula = anyMatricula;
        this.curs = curs;
    }

    public String infoAlumne() {
        return "Nom: " + this.nom
                + " - Edat: " + this.edat
                + " - Any Matrícula: " + this.anyMatricula
                + " - Curs:" + this.curs;
    }
}
