

public class Mecanic extends Treballador {

  private String especialitat;

  public Mecanic (String nom, int edat, String numSegSocial, String especialitat) {
    super(nom, edat, numSegSocial);
    this.especialitat = especialitat;
  }

  @Override
  public String mostrarDades() {
    return super.mostrarDades() +  " - Especialitat: " + this.especialitat;
  }

  public static void main(String[] args) {
    Mecanic m1 = new Mecanic("Joan", 23, "08/1234567/95", "xapa");
    System.out.println(m1.dadesMecanic());

    Treballador m2 = new Mecanic("Joan", 23, "08/1234567/95", "fusta");
    System.out.println(m2.dadesTreballador());
  }

}
