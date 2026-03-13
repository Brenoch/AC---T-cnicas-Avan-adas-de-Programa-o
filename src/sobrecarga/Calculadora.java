package sobrecarga;

/**
 * Classe que representa uma calculadora simples.
 */
public class Calculadora {

    /**
     * Soma dois números.
     *
     * @param a primeiro número
     * @param b segundo número
     * @return resultado da soma
     */
    public final double somar(final double a, final double b) {
        return a + b;
    }

    /**
     * Soma três números.
     *
     * @param a primeiro número
     * @param b segundo número
     * @param c terceiro número
     * @return resultado da soma
     */
    public static double somar(
            final double a,
            final double b,
            final double c
    ) {
        return a + b + c;
    }

    /**
     * Subtrai dois números.
     *
     * @param a primeiro número
     * @param b segundo número
     * @return resultado da subtração
     */
    public static double subtrair(final double a, final double b) {
        return a - b;
    }
}

