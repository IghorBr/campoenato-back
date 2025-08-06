package ib.app.championship.util;

import java.math.BigDecimal;

public class Utils {

    private Utils() {}

    public static boolean maiorQue(BigDecimal valor1, BigDecimal valor2) {
        return valor1.compareTo(valor2) > 0;
    }

    public static boolean menorQue(BigDecimal valor1, BigDecimal valor2) {
        return valor1.compareTo(valor2) < 0;
    }

    public static boolean igual(BigDecimal valor1, BigDecimal valor2) {
        return valor1.compareTo(valor2) == 0;
    }

    public static boolean maiorOuIgual(BigDecimal valor1, BigDecimal valor2) {
        return valor1.compareTo(valor2) >= 0;
    }

    public static boolean menorOuIgual(BigDecimal valor1, BigDecimal valor2) {
        return valor1.compareTo(valor2) <= 0;
    }
}
