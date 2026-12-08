package com.alejandro.commons.utils;

import com.alejandro.commons.exceptions.DatoInvalidoException;

import java.math.BigDecimal;

public class ValoresNumericosUtils {

    public static <N extends Number> void validarNumeroRequerido(N numero, String mensaje){
        if (numero == null)
            throw new com.alejandro.commons.exceptions.DatoInvalidoException(mensaje);
    }

    public static void validarEnteroPositivo(Integer numero, String mensaje){

        validarNumeroRequerido(numero, mensaje);

        if (numero <= 0)
            throw new DatoInvalidoException(mensaje);


    }

    public static void validarMaximo(Integer numero, int maximo, String mensaje) {
        validarNumeroRequerido(numero, mensaje);
        if (numero > maximo)
            throw new DatoInvalidoException(mensaje);
    }

    public static void validarBigDecimalPositivo (BigDecimal numero, String mensaje){

        validarNumeroRequerido(numero, mensaje);

        if (numero.compareTo(BigDecimal.ZERO) <= 0)
            throw new DatoInvalidoException(mensaje);
    }

    public static void validarLongPositivo( Long numero, String mensaje){
        validarNumeroRequerido(numero, mensaje);
        if (numero<0)
            throw new DatoInvalidoException(mensaje);
    }

    public static void validarRangoShort(Short numero, short min, short max, String mensaje) {

        validarNumeroRequerido(numero, mensaje);

        if (numero < min || numero > max)
            throw new DatoInvalidoException(mensaje);
    }

    public static void validarRangoDouble(Double numero,
                                          double minimo,
                                          double maximo,
                                          String mensaje) {

        validarNumeroRequerido(numero, mensaje);

        if (!Double.isFinite(numero) || numero < minimo || numero > maximo)
            throw new DatoInvalidoException(mensaje);
    }


}
