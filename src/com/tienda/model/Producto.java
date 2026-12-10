package com.tienda.model;

import com.tienda.util.Validador;

/**
 * Representa un producto disponible en la tienda con código, nombre, precio y existencia.
 */
public class Producto {

  private String codigo;
  private String nombre;
  private double precio;
  private int existencia;

  /**
   * Crea una nueva instancia de {@code Producto} validando todos sus atributos.
   *
   * @param codigo identificador único del producto
   * @param nombre nombre descriptivo del producto
   * @param precio precio unitario del producto; debe ser mayor que cero
   * @param existencia cantidad disponible en inventario; debe ser mayor que cero
   * @throws IllegalArgumentException si algún texto está vacío o si precio o existencia no son
   *     positivos
   */
  public Producto(String codigo, String nombre, double precio, int existencia) {
    Validador.validarTextoNoVacio(codigo, "codigo");
    Validador.validarTextoNoVacio(nombre, "nombre");
    Validador.validarPositivo(precio, "precio");
    Validador.validarPositivo(existencia, "existencia");
    this.codigo = codigo.trim();
    this.nombre = nombre.trim();
    this.precio = precio;
    this.existencia = existencia;
  }

  /**
   * Obtiene el código del producto.
   *
   * @return código del producto
   */
  public String getCodigo() {
    return codigo;
  }

  /**
   * Establece el código del producto.
   *
   * @param codigo nuevo código del producto; no puede ser nulo ni vacío
   * @throws IllegalArgumentException si el código es nulo o está en blanco
   */
  public void setCodigo(String codigo) {
    Validador.validarTextoNoVacio(codigo, "codigo");
    this.codigo = codigo.trim();
  }

  /**
   * Obtiene el nombre del producto.
   *
   * @return nombre del producto
   */
  public String getNombre() {
    return nombre;
  }

  /**
   * Establece el nombre del producto.
   *
   * @param nombre nuevo nombre del producto; no puede ser nulo ni vacío
   * @throws IllegalArgumentException si el nombre es nulo o está en blanco
   */
  public void setNombre(String nombre) {
    Validador.validarTextoNoVacio(nombre, "nombre");
    this.nombre = nombre.trim();
  }

  /**
   * Obtiene el precio unitario del producto.
   *
   * @return precio del producto
   */
  public double getPrecio() {
    return precio;
  }

  /**
   * Establece el precio unitario del producto.
   *
   * @param precio nuevo precio del producto; debe ser un número positivo
   * @throws IllegalArgumentException si el precio es menor o igual a cero
   */
  public void setPrecio(double precio) {
    Validador.validarPositivo(precio, "precio");
    this.precio = precio;
  }

  /**
   * Obtiene la cantidad disponible en existencia.
   *
   * @return existencia del producto
   */
  public int getExistencia() {
    return existencia;
  }

  /**
   * Establece la cantidad disponible en existencia.
   *
   * @param existencia nueva existencia del producto; debe ser un entero positivo
   * @throws IllegalArgumentException si la existencia es menor o igual a cero
   */
  public void setExistencia(int existencia) {
    Validador.validarPositivo(existencia, "existencia");
    this.existencia = existencia;
  }

  /**
   * Muestra en consola la información detallada del producto.
   */
  public void mostrarInformacion() {
    System.out.println("Código: " + codigo);
    System.out.println("Nombre: " + nombre);
    System.out.println("Precio: " + Validador.formatearPrecio(precio));
    System.out.println("Existencia: " + existencia);
  }
}
