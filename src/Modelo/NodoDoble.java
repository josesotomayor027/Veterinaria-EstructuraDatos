/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class NodoDoble {
    public Producto producto;
    public NodoDoble siguiente;
    public NodoDoble anterior; // Puntero hacia atrás (Exclusivo de Lista Doble)

    public NodoDoble(Producto producto) {
        this.producto = producto;
        this.siguiente = null;
        this.anterior = null;
    }
}

