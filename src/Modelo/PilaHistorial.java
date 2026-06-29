/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class PilaHistorial {
    private NodoConsulta tope; // Puntero que apunta al último elemento insertado arriba de la pila

    public PilaHistorial() {
        this.tope = null; // Al inicializar, la pila comienza vacía
    }

    // --- OPERACIÓN: PUSH (Apilar / Insertar arriba) ---
    // Significado: Agrega un nuevo elemento en la parte superior (tope) de la pila.
    public void push(String anotacion) {
        NodoConsulta nuevo = new NodoConsulta(anotacion);
        nuevo.siguiente = tope; // El nuevo nodo apunta hacia el antiguo tope que queda abajo
        tope = nuevo; // El nuevo nodo se convierte en el nuevo tope superior
    }

    // --- OPERACIÓN: POP (Desapilar / Eliminar y extraer de arriba) ---
    // Significado: Retira y devuelve el elemento que se encuentra en la parte superior (tope).
    public String pop() {
        if (tope == null) return "No hay historiales";
        String texto = tope.anotacion; // Guardamos el texto del elemento que vamos a retirar
        tope = tope.siguiente; // El tope baja al nodo que estaba inmediatamente abajo
        return texto; // Retornamos el texto eliminado
    }

    // --- OPERACIÓN: PEEK (Mirar / Observar el tope sin borrar) ---
    // Significado: Devuelve el elemento del tope para inspeccionarlo, pero NO lo elimina de la memoria.
    public String peek() {
        if (tope == null) return "Sin consultas previas";
        return tope.anotacion; // Solo lee el dato del nodo superior
    }

    // --- OPERACIÓN: ISEMPTY (¿Está vacía?) ---
    // Significado: Verifica si la estructura no contiene ningún elemento (devuelve verdadero o falso).
    public boolean isEmpty() {
        return (this.tope == null); // Si el tope es null, significa que la pila está totalmente vacía
    }

    // --- OPERACIÓN: SIZE (Tamaño / Medición de la Pila) ---
    // Significado: Cuenta dinámicamente cuántos elementos o nodos hay almacenados actualmente en la pila.
    public int size() {
        int contador = 0;
        NodoConsulta temp = tope; // Empezamos a contar desde arriba
        while (temp != null) {
            contador++;
            temp = temp.siguiente; // Saltamos de nodo en nodo hacia abajo hasta llegar al final
        }
        return contador; // Retorna la cantidad total de elementos
    }

    // --- OPERACIÓN: CLEAR (Limpiar / Vaciar todo) ---
    // Significado: Elimina por completo todos los elementos de la pila reiniciándola a cero.
    public void clear() {
        this.tope = null; // Al desconectar el tope, el recolector de basura de Java libera toda la memoria colgada
    }

    // Método getter necesario para que el controlador pueda leer y listar los nodos en la interfaz
    public NodoConsulta getTope() { 
        return tope; 
    }
}

