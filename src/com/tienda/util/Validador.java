package com.tienda.util;

import java.util.Locale;

/**
 * Clase utilitaria con métodos de validación y formato para productos de la tienda.
 */
public final class Validador {

  private Validador() {
    // Evita la instanciación de la clase utilitaria.
  }

  /**
   * Verifica que un texto no sea nulo ni esté vacío o compuesto solo por espacios.
   *
   * @param valor texto a validar
   * @param nombreCampo nombre descriptivo del campo para el mensaje de error
   * @throws IllegalArgumentException si el texto es nulo o está en blanco
   */
  public static void validarTextoNoVacio(String valor, String nombreCampo) {
    if (valor == null || valor.trim().isEmpty()) {
      throw new IllegalArgumentException(
          "El campo '" + nombreCampo + "' no puede ser nulo ni estar vacío.");
    }
  }

  /**
   * Verifica que un valor decimal sea estrictamente positivo y finito.
   *
   * @param valor valor numérico decimal a validar
   * @param nombreCampo nombre descriptivo del campo para el mensaje de error
   * @throws IllegalArgumentException si el valor es menor o igual a cero o no es finito
   */
  public static void validarPositivo(double valor, String nombreCampo) {
    if (Double.isNaN(valor) || Double.isInfinite(valor) || valor <= 0.0) {
      throw new IllegalArgumentException(
          "El campo '" + nombreCampo + "' debe ser un número positivo mayor que cero.");
    }
  }

  /**
   * Verifica que un valor entero sea estrictamente positivo.
   *
   * @param valor valor entero a validar
   * @param nombreCampo nombre descriptivo del campo para el mensaje de error
   * @throws IllegalArgumentException si el valor es menor o igual a cero
   */
  public static void validarPositivo(int valor, String nombreCampo) {
    if (valor <= 0) {
      throw new IllegalArgumentException(
          "El campo '" + nombreCampo + "' debe ser un entero positivo mayor que cero.");
    }
  }

  /**
   * Formatea un precio monetario con signo de moneda y dos decimales usando punto decimal.
   *
   * @param precio valor del precio a formatear
   * @return cadena formateada (por ejemplo, "$15000.00")
   */
  public static String formatearPrecio(double precio) {
    return String.format(Locale.US, "$%.2f", precio);
  }
}
