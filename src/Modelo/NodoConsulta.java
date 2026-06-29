/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class NodoConsulta {
    public String anotacion;
    public NodoConsulta siguiente;

    public NodoConsulta(String anotacion) {
        this.anotacion = anotacion;
        this.siguiente = null;
    }
}

