
public class Calculadora {
    
 public double calcular(double a, double b, String operacion) {

        switch (operacion) {
            case "suma":
                return a + b;

            case "resta":
                return a - b;

            case "multiplicacion":
                return a * b;

            case "division":
                if (b != 0) {
                    return a / b;
                } else {
                    return 0;
                }

            default:
                return 0;
        }
    }
}
