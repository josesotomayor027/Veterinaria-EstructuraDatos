/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.LinkedList;

public class ColaAtencion {
    private LinkedList<Mascota> listaTurnos;

    public ColaAtencion() {
        this.listaTurnos = new LinkedList<>();
    }

    public void registrarTurnoAlFinal(Mascota m) {
        listaTurnos.addLast(m);
    }

    public Mascota atenderSiguiente() {
        if (listaTurnos.isEmpty()) return null;
        return listaTurnos.pollFirst();
    }

    public LinkedList<Mascota> getListaTurnos() {
        return listaTurnos;
    }
}

