/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import javax.swing.JOptionPane;

/**
 *
 * @author USUARIO
 */
public class ArregloPacientes {

    private Mascota[] pacientes;
    private int indice;

    public ArregloPacientes(int tamano) {
        pacientes = new Mascota[tamano];
        indice = 0;
    }

    public void insertar(Mascota m) {
        if (indice < pacientes.length) {
            pacientes[indice] = m;
            indice++;
        }
    }

    public boolean existeId(int id) {
        for (int i = 0; i < indice; i++) {
            if (pacientes[i].getId() == id) {
                return true; // Ya existe
            }
        }
        return false; // No existe
    }

    // Algoritmo de la Semana 4: Ordenamiento Burbuja
    public void ordenarPorBurbuja() {
        for (int i = 0; i < indice - 1; i++) {
            for (int j = 0; j < indice - 1 - i; j++) {
                if (pacientes[j].getNombre().compareToIgnoreCase(pacientes[j + 1].getNombre()) > 0) {
                    Mascota temp = pacientes[j];
                    pacientes[j] = pacientes[j + 1];
                    pacientes[j + 1] = temp;
                }
            }
        }
    }

    // Método de Inserción (Semana 5)
    public void ordenarPorInsercion() {
        for (int i = 1; i < indice; i++) {
            Mascota aux = pacientes[i];
            int j = i - 1;
            while (j >= 0 && pacientes[j].getNombre().compareToIgnoreCase(aux.getNombre()) > 0) {
                pacientes[j + 1] = pacientes[j];
                j--;
            }
            pacientes[j + 1] = aux;
        }
    }

// Método de Selección (Semana 5)
    public void ordenarPorSeleccion() {
        for (int i = 0; i < indice - 1; i++) {
            int minimo = i;
            for (int j = i + 1; j < indice; j++) {
                if (pacientes[j].getNombre().compareToIgnoreCase(pacientes[minimo].getNombre()) < 0) {
                    minimo = j;
                }
            }
            Mascota temp = pacientes[i];
            pacientes[i] = pacientes[minimo];
            pacientes[minimo] = temp;
        }
    }

    // Método para ordenar por ID (Requisito obligatorio para Búsqueda Binaria)
    public void ordenarPorId() {
        for (int i = 0; i < indice - 1; i++) {
            for (int j = 0; j < indice - 1 - i; j++) {
                if (pacientes[j].getId() > pacientes[j + 1].getId()) {
                    Mascota temp = pacientes[j];
                    pacientes[j] = pacientes[j + 1];
                    pacientes[j + 1] = temp;
                }
            }
        }
    }

// ALGORITMO DE BÚSQUEDA BINARIA (Eficiencia O(log n))
 public int busquedaBinaria(int idBuscado) {
    int inicio = 0;
    // Usamos el tamaño total del arreglo directamente para evitar errores de variables
    int fin = this.pacientes.length - 1; 

    while (inicio <= fin) {
        int centro = (inicio + fin) / 2;
        
        // Si la posición está vacía o es nula, retrocedemos el límite seguro
        if (this.pacientes[centro] == null) {
            fin = centro - 1;
            continue;
        }

        int idCentro = this.pacientes[centro].getId();

        if (idBuscado == idCentro) {
            return centro; // ¡Encontrado!
        } else if (idBuscado < idCentro) {
            fin = centro - 1; 
        } else {
            inicio = centro + 1; 
        }
    }
    return -1; // No se encontró
}




    public Mascota[] getLista() {
        return pacientes;
    }

    // Ficha 2: Medición
    public int obtenerCantidadActual() {
        return this.indice; // Retorna cuántos elementos reales hay guardados
    }
    
    public Mascota getPaciente(int posicion) {
    return this.pacientes[posicion];
}

   


}
