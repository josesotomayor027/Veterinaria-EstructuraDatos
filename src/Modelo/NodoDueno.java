/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USUARIO
 */
public class NodoDueno {
    
     public Dueno dato;
    public NodoDueno siguiente;

    public NodoDueno(Dueno dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
