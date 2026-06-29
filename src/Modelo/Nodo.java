/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USUARIO
 */
public class Nodo {
    
     public Mascota mascota; // El dato
    public Nodo siguiente;  // El puntero

    public Nodo(Mascota mascota) {
        this.mascota = mascota;
        this.siguiente = null;
    }
}
