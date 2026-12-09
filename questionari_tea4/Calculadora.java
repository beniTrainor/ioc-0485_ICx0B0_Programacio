public class Calculadora {
    private int operador1;
    private int operador2;
    private String operacio;
    Calculadora(int operador1, int operador2, String operacio) {
        this.operador1 = operador1;
        this.operador2 = operador2;
        this.operacio = operacio;
    }
    public String resultat() {
        int result = 0;
        if (operacio.equals("+")) result = (operador1+operador2);
        else if (operacio.equals("-")) result = (operador1-operador2);

        return Integer.toString(result);
    }    
}
