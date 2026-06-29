/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import javax.swing.JOptionPane;

public class ListaDoble {
    private NodoDoble inicio;
    private NodoDoble fin;

    public ListaDoble() {
        this.inicio = null;
        this.fin = null;
    }

    // --- OPERACIÓN 1: INSERTAR AL FINAL  ---
    public void insertarAlFinal(Producto p) {
        NodoDoble nuevo = new NodoDoble(p);
        if (inicio == null) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            nuevo.anterior = fin;
            fin = nuevo;
        }
    }

    // --- OPERACIÓN 2: INSERTAR AL INICIO  
    public void insertarAlInicio(Producto p) {
        NodoDoble nuevo = new NodoDoble(p);
        if (inicio == null) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            nuevo.siguiente = inicio;
            inicio.anterior = nuevo; // El antiguo inicio ahora apunta hacia atrás al nuevo
            inicio = nuevo; // El nuevo nodo se convierte en la nueva cabeza
        }
    }

    // --- OPERACIÓN 3: ELIMINAR DEL INICIO 
    public Producto eliminarDelInicio() {
        if (inicio == null) return null; // Lista vacía
        
        Producto eliminado = inicio.producto;
        if (inicio == fin) { // Solo había un elemento
            inicio = null;
            fin = null;
        } else {
            inicio = inicio.siguiente; // Avanzamos el inicio
            inicio.anterior = null; // Rompemos el enlace hacia atrás
        }
        return eliminado;
    }

    // --- OPERACIÓN 4: ELIMINAR DEL FINAL 
    public Producto eliminarDelFinal() {
        if (fin == null) return null; // Lista vacía
        
        Producto eliminado = fin.producto;
        if (inicio == fin) { // Solo había un elemento
            inicio = null;
            fin = null;
        } else {
            fin = fin.anterior; // Retrocedemos el fin
            fin.siguiente = null; // Rompemos el enlace hacia adelante
        }
        return eliminado;
    }

    public Producto buscarPorCodigo(String codigo) {
        NodoDoble temp = inicio;
        while (temp != null) {
            if (temp.producto.getCodigo().equals(codigo)) {
                return temp.producto;
            }
            temp = temp.siguiente;
        }
        return null;
    }

    public NodoDoble getInicio() { return inicio; }
    public boolean isEmpty() { return inicio == null; }
}


