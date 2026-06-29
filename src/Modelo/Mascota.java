/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Mascota {
    private int id;
    private String nombre;
    private String especie;
    private Dueno dueno;

    public Mascota(int id, String nombre, String especie, Dueno dueno) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.dueno = dueno;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public Dueno getDueno() { return dueno; } // Muy importante para el controlador
}


