package com.tienda.app;

import com.tienda.model.Producto;
import java.util.ArrayList;
import java.util.List;

/**
 * Aplicación principal para administrar y mostrar productos de una tienda.
 */
public final class TiendaApp {

  private TiendaApp() {
    // Evita la instanciación de la clase principal.
  }

  /**
   * Punto de entrada de la aplicación. Crea tres productos, los almacena en un {@link ArrayList} y
   * muestra la información de cada uno en consola.
   *
   * @param args argumentos de línea de comandos (no utilizados)
   */
  public static void main(String[] args) {
    List<Producto> productos = new ArrayList<>();

    productos.add(new Producto("P001", "Laptop", 15000.00, 10));
    productos.add(new Producto("P002", "Mouse", 350.00, 25));
    productos.add(new Producto("P003", "Teclado", 850.00, 15));

    for (Producto producto : productos) {
      producto.mostrarInformacion();
      System.out.println();
    }
  }
}
