/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import javax.swing.JOptionPane;

public class ListaEnlazada {
    private NodoDueno inicio;
    private int tamano;

    public ListaEnlazada() {
        this.inicio = null;
        this.tamano = 0;
    }

    // --- OPERACIONES BÁSICAS (Semana 10) ---
    
    public void insertar(Dueno nuevoDueno) {
        NodoDueno nuevoNodo = new NodoDueno(nuevoDueno);
        if (inicio == null) {
            inicio = nuevoNodo;
        } else {
            NodoDueno temporal = inicio;
            while (temporal.siguiente != null) {
                temporal = temporal.siguiente;
            }
            temporal.siguiente = nuevoNodo;
        }
        tamano++;
    }

    public boolean eliminar(String dni) {
        if (inicio == null) return false;

        if (inicio.dato.getDni().equals(dni)) {
            inicio = inicio.siguiente;
            tamano--;
            return true;
        }

        NodoDueno anterior = inicio;
        NodoDueno actual = inicio.siguiente;
        while (actual != null) {
            if (actual.dato.getDni().equals(dni)) {
                anterior.siguiente = actual.siguiente;
                tamano--;
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false;
    }
    
    public boolean existeDni(String dni) {
    NodoDueno temp = inicio;
    while (temp != null) {
        if (temp.dato.getDni().equals(dni)) {
            return true; // Ya existe
        }
        temp = temp.siguiente;
    }
    return false; // No existe
    }

    // --- CONVERSIÓN PARA ORDENAMIENTO ---
    
    public Dueno[] obtenerComoArreglo() {
        Dueno[] arreglo = new Dueno[tamano];
        NodoDueno temp = inicio;
        int i = 0;
        while (temp != null) {
            arreglo[i++] = temp.dato;
            temp = temp.siguiente;
        }
        return arreglo;
    }

    // --- ALGORITMOS DE ORDENAMIENTO AVANZADO (Semana 3) ---

    // 1. SHELL SORT
    public void shellSort(Dueno[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Dueno temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap].getNombre().compareToIgnoreCase(temp.getNombre()) > 0; j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }
        }
    }

    // 2. QUICK SORT
    public void quickSort(Dueno[] arr, int low, int high) {
        if (low < high) {
            int pi = particion(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int particion(Dueno[] arr, int low, int high) {
        String pivote = arr[high].getNombre();
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j].getNombre().compareToIgnoreCase(pivote) < 0) {
                i++;
                Dueno temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Dueno temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // 3. MERGE SORT
    public void mergeSort(Dueno[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    private void merge(Dueno[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        Dueno L[] = new Dueno[n1];
        Dueno R[] = new Dueno[n2];
        for (int i = 0; i < n1; ++i) L[i] = arr[l + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[m + 1 + j];
        
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i].getNombre().compareToIgnoreCase(R[j].getNombre()) <= 0) {
                arr[k] = L[i]; i++;
            } else {
                arr[k] = R[j]; j++;
            }
            k++;
        }
        while (i < n1) { arr[k] = L[i]; i++; k++; }
        while (j < n2) { arr[k] = R[j]; j++; k++; }
    }

    // Getters necesarios
    public NodoDueno getInicio() { return inicio; }
    public int getTamano() { return tamano; }
}


