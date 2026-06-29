/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.*;
import Vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VeterinariaControler implements ActionListener {

    private FrmMenuPrincipal vistaMenu;
    private FrmRegistroMascota vistaRegistro;
    private FrmGestionDuenos vistaDuenos;
    private FrmTriajePilas vistaPilas;
    private FrmTurnosColas vistaColas;
    private FrmInventario vistaInventario; // Quinta ventana

    private ArregloPacientes modeloPacientes;
    private ListaEnlazada modeloDuenos;
    private PilaHistorial modeloPila;
    private ColaAtencion modeloCola;
    private ListaDoble modeloInventario;   // Estructura Semana 7

    public VeterinariaControler(FrmMenuPrincipal menu, FrmRegistroMascota registro, FrmGestionDuenos gestionD,
            FrmTriajePilas triajeP, FrmTurnosColas turnosC, FrmInventario inventarioI) {
        this.vistaMenu = menu;
        this.vistaRegistro = registro;
        this.vistaDuenos = gestionD;
        this.vistaPilas = triajeP;
        this.vistaColas = turnosC;
        this.vistaInventario = inventarioI;

        this.modeloPacientes = new ArregloPacientes(10000);
        this.modeloDuenos = new ListaEnlazada();
        this.modeloPila = new PilaHistorial();
        this.modeloCola = new ColaAtencion();
        this.modeloInventario = new ListaDoble();

        // Listeners: Registro Mascotas
        this.vistaRegistro.btnGuardar.addActionListener(this);
        this.vistaRegistro.btnBurbuja.addActionListener(this);
        this.vistaRegistro.btnInsercion.addActionListener(this);
        this.vistaRegistro.btnSeleccion.addActionListener(this);
        this.vistaRegistro.btnVolver.addActionListener(this);

        // Listeners: Gestión Dueños
        this.vistaDuenos.btnEliminarDueno.addActionListener(this);
        this.vistaDuenos.btnMerge.addActionListener(this);
        this.vistaDuenos.btnQuick.addActionListener(this);
        this.vistaDuenos.btnShell.addActionListener(this);
        this.vistaDuenos.btnVolver.addActionListener(this);

        // Listeners: Pilas (Triaje)
        this.vistaPilas.btnPush.addActionListener(this);
        this.vistaPilas.btnPop.addActionListener(this);
        this.vistaPilas.btnPeek.addActionListener(this);
        this.vistaPilas.btnSize.addActionListener(this);
        this.vistaPilas.btnClear.addActionListener(this);
        this.vistaPilas.btnVolver.addActionListener(this);

        // Listeners: Colas (Turnos)
        this.vistaColas.btnEncolarBanio.addActionListener(this);
        this.vistaColas.btnAtenderBanio.addActionListener(this);
        this.vistaColas.btnVolver.addActionListener(this);

        // --- LISTENERS: INVENTARIO (LISTA DOBLE - SEMANA 7) ---
        this.vistaInventario.btnInsertarFinal.addActionListener(this);
        this.vistaInventario.btnInsertarInicio.addActionListener(this);
        this.vistaInventario.btnEliminarInicio.addActionListener(this);
        this.vistaInventario.btnEliminarFinal.addActionListener(this);
        this.vistaInventario.btnBuscarProd.addActionListener(this);
        this.vistaInventario.btnVolver.addActionListener(this);
        this.vistaInventario.btnBuscarProd.addActionListener(this);
        this.vistaInventario.btnVolver.addActionListener(this);

        this.vistaRegistro.btnAleatorio.addActionListener(this);
        this.vistaRegistro.btnEliminarTodo.addActionListener(this);
        this.vistaRegistro.btnBuscarBinario.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // --- NAVEGACIÓN ---
        if (e.getSource() == vistaRegistro.btnVolver) {
            vistaRegistro.setVisible(false);
        }
        if (e.getSource() == vistaDuenos.btnVolver) {
            vistaDuenos.setVisible(false);
        }
        if (e.getSource() == vistaPilas.btnVolver) {
            vistaPilas.setVisible(false);
        }
        if (e.getSource() == vistaColas.btnVolver) {
            vistaColas.setVisible(false);
        }
        if (e.getSource() == vistaInventario.btnVolver) {
            vistaInventario.setVisible(false);
        }

        // --- REGISTRO MASCOTAS ---
        if (e.getSource() == vistaRegistro.btnGuardar) {
            registrarTodo();
        }

        // --- ORDENAMIENTOS MASCOTAS ---
        if (e.getSource() == vistaRegistro.btnBurbuja) {
            botonBurbujaActionPerformed();
        }
        if (e.getSource() == vistaRegistro.btnInsercion) {
            botonInsercionActionPerformed();
        }
        if (e.getSource() == vistaRegistro.btnSeleccion) {
            botonSeleccionActionPerformed();
        }

        // --- ORDENAMIENTOS DUEÑOS ---
        if (e.getSource() == vistaDuenos.btnMerge || e.getSource() == vistaDuenos.btnQuick || e.getSource() == vistaDuenos.btnShell) {
            ordenarDueñosAvanzado(e);
        }
        if (e.getSource() == vistaDuenos.btnEliminarDueno) {
            eliminarDueno();
        }

        // --- PILAS: TRIAJE/CONSULTAS ---
        if (e.getSource() == vistaPilas.btnPush) {
            String texto = vistaPilas.txtHistorialClinico.getText();
            if (!texto.trim().isEmpty()) {
                modeloPila.push(texto);
                actualizarAreaPila();
                vistaPilas.txtHistorialClinico.setText("");
            }
        }
        if (e.getSource() == vistaPilas.btnPop) {
            if (modeloPila.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Pila vacía.");
            } else {
                JOptionPane.showMessageDialog(null, "Eliminado del tope:\n" + modeloPila.pop());
                actualizarAreaPila();
            }
        }
        if (e.getSource() == vistaPilas.btnPeek) {
            JOptionPane.showMessageDialog(null, "Tope actual:\n" + modeloPila.peek());
        }
        if (e.getSource() == vistaPilas.btnSize) {
            JOptionPane.showMessageDialog(null, "Tamaño: " + modeloPila.size());
        }
        if (e.getSource() == vistaPilas.btnClear) {
            modeloPila.clear();
            actualizarAreaPila();
        }

        // --- COLAS: TURNOS ---
        if (e.getSource() == vistaColas.btnEncolarBanio) {
            String nPerro = vistaColas.txtNombreBanio.getText();
            if (!nPerro.trim().isEmpty()) {
                modeloCola.registrarTurnoAlFinal(new Mascota(0, nPerro, "Estética", null));
                actualizarListaCola();
                vistaColas.txtNombreBanio.setText("");
            }
        }
        if (e.getSource() == vistaColas.btnAtenderBanio) {
            Mascota atendido = modeloCola.atenderSiguiente();
            if (atendido != null) {
                JOptionPane.showMessageDialog(null, "Atendiendo a: " + atendido.getNombre());
                actualizarListaCola();
            } else {
                JOptionPane.showMessageDialog(null, "Cola vacía.");
            }
        }

        // --- LÓGICA SEMANA 7: INVENTARIO (LISTA DOBLE) ---
        // Inserciones
        if (e.getSource() == vistaInventario.btnInsertarFinal) {
            registrarMedicina(false);
        }
        if (e.getSource() == vistaInventario.btnInsertarInicio) {
            registrarMedicina(true);
        }

// Eliminaciones
        if (e.getSource() == vistaInventario.btnEliminarInicio) {
            if (modeloInventario.isEmpty()) {
                JOptionPane.showMessageDialog(null, "La lista doble está vacía.");
            } else {
                Producto p = modeloInventario.eliminarDelInicio();
                JOptionPane.showMessageDialog(null, "Se eliminó del inicio: " + p.getNombre());
                actualizarTablaProductos();
            }
        }
        if (e.getSource() == vistaInventario.btnEliminarFinal) {
            if (modeloInventario.isEmpty()) {
                JOptionPane.showMessageDialog(null, "La lista doble está vacía.");
            } else {
                Producto p = modeloInventario.eliminarDelFinal();
                JOptionPane.showMessageDialog(null, "Se eliminó del final: " + p.getNombre());
                actualizarTablaProductos();
            }
        }

        if (e.getSource() == vistaInventario.btnBuscarProd) {
            buscarMedicina();
        }

        if (e.getSource() == vistaRegistro.btnAleatorio) {
            generarDatosAleatorios();
        }

        if (e.getSource() == vistaRegistro.btnEliminarTodo) { // Tu nuevo botón
            eliminarTodo();
        }

        if (e.getSource() == vistaRegistro.btnBuscarBinario) {
            botonBusquedaBinariaActionPerformed();
        }

       

    }

    private void registrarMedicina(boolean alInicio) {
        try {
            String cod = vistaInventario.txtCodigo.getText();
            String nom = vistaInventario.txtNombreProd.getText();
            double pre = Double.parseDouble(vistaInventario.txtPrecio.getText());

            Producto p = new Producto(cod, nom, pre);

            if (alInicio) {
                modeloInventario.insertarAlInicio(p); // Operación de la Semana 7
            } else {
                modeloInventario.insertarAlFinal(p);  // Operación de la Semana 7
            }

            actualizarTablaProductos();
            vistaInventario.txtCodigo.setText("");
            vistaInventario.txtNombreProd.setText("");
            vistaInventario.txtPrecio.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Verifique los datos numéricos.");
        }
    }

    private void buscarMedicina() {
        String codBuscado = vistaInventario.txtBuscarCodigo.getText();
        Producto encontrado = modeloInventario.buscarPorCodigo(codBuscado);
        if (encontrado != null) {
            String info = "¡Producto Localizado!\nDescripción: " + encontrado.getNombre() + "\nPrecio: S/." + encontrado.getPrecio();
            JOptionPane.showMessageDialog(null, info, "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Código no registrado en el inventario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarTablaProductos() {
        DefaultTableModel tabla = (DefaultTableModel) vistaInventario.modeloTabla;
        tabla.setRowCount(0);
        NodoDoble temp = modeloInventario.getInicio();
        // Recorrido secuencial sobre enlaces dobles
        while (temp != null) {
            tabla.addRow(new Object[]{temp.producto.getCodigo(), temp.producto.getNombre(), temp.producto.getPrecio()});
            temp = temp.siguiente;
        }
    }

    private void actualizarAreaPila() {
        vistaPilas.txtAreaHistorialCompleto.setText("");
        NodoConsulta temp = modeloPila.getTope();
        while (temp != null) {
            vistaPilas.txtAreaHistorialCompleto.append("- " + temp.anotacion + "\n");
            temp = temp.siguiente;
        }
    }

    private void actualizarListaCola() {
        vistaColas.modeloListaBanio.clear();
        for (Mascota m : modeloCola.getListaTurnos()) {
            vistaColas.modeloListaBanio.addElement(m.getNombre());
        }
    }

    private void registrarTodo() {
        try {
            // 1. Capturar los datos de la interfaz gráfica
            int id = Integer.parseInt(vistaRegistro.txtId.getText());
            String dni = vistaRegistro.txtDniDueno.getText();
            String nomM = vistaRegistro.txtNombre.getText();
            String esp = vistaRegistro.txtEspecie.getText();
            String nomD = vistaRegistro.txtNombreDueno.getText();

            // 2. VALIDACIÓN DE DUPLICADOS (La solución al problema)
            if (modeloPacientes.existeId(id)) {
                JOptionPane.showMessageDialog(null, "Error: El ID de mascota " + id + " ya se encuentra registrado.", "Registro Duplicado", JOptionPane.WARNING_MESSAGE);
                return; // Detiene el método por completo para que no agregue nada
            }

            if (modeloDuenos.existeDni(dni)) {
                JOptionPane.showMessageDialog(null, "Error: El DNI de dueño " + dni + " ya se encuentra registrado.", "Registro Duplicado", JOptionPane.WARNING_MESSAGE);
                return; // Detiene el método por completo
            }

            // 3. Si pasa las validaciones, procede a guardar normalmente
            Dueno d = new Dueno(dni, nomD);
            Mascota m = new Mascota(id, nomM, esp, d);

            modeloDuenos.insertar(d);
            modeloPacientes.insertar(m);

            // 4. Refrescar la interfaz y limpiar
            actualizarTablaMascotas();
            actualizarTablaDuenos();
            limpiarCampos();

            JOptionPane.showMessageDialog(null, "Registro completado con éxito.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Error: Verifique que el ID sea un valor numérico válido.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al registrar los datos.");
        }
    }

    private void ordenarDueñosAvanzado(ActionEvent e) {
        Dueno[] arr = modeloDuenos.obtenerComoArreglo();
        if (arr.length == 0) {
            return;
        }
        // 1. Declarar variables para medir el tiempo
        long tiempoInicio = 0;
        long tiempoFin = 0;
        String metodoUsado = "";

        if (e.getSource() == vistaDuenos.btnMerge) {
            metodoUsado = "Merge Sort";
            tiempoInicio = System.nanoTime();
            this.modeloDuenos.mergeSort(arr, 0, arr.length - 1);
            tiempoFin = System.nanoTime();

        } else if (e.getSource() == vistaDuenos.btnQuick) {
            metodoUsado = "Quick Sort";
            tiempoInicio = System.nanoTime();
            this.modeloDuenos.quickSort(arr, 0, arr.length - 1);
            tiempoFin = System.nanoTime();

        } else if (e.getSource() == vistaDuenos.btnShell) {
            metodoUsado = "Shell Sort";
            tiempoInicio = System.nanoTime();
            this.modeloDuenos.shellSort(arr);
            tiempoFin = System.nanoTime();
        }

        // 2. Calcular tiempo total
        long tiempoTotal = tiempoFin - tiempoInicio;

        // 3. Mostrar el cuadro flotante con el resultado
        if (!metodoUsado.isEmpty()) {
            JOptionPane.showMessageDialog(null, metodoUsado + " tardó: " + tiempoTotal + " ns", "Rendimiento Lista", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void actualizarTablaMascotas() {
        DefaultTableModel tabla = (DefaultTableModel) vistaRegistro.modeloTabla;
        tabla.setRowCount(0);
        // Limpia la tabla y recorre el arreglo de pacientes...
        // Cambia getCantidad() por obtenerCantidad()
        for (int i = 0; i < this.modeloPacientes.obtenerCantidadActual(); i++) {
            Mascota m = this.modeloPacientes.getPaciente(i);

            if (m != null) {
                // Creamos la fila para la tabla de la interfaz
                Object[] fila = new Object[5]; // Asegúrate de tener el tamaño de columnas correcto
                fila[0] = m.getId();
                fila[1] = m.getNombre();
                fila[2] = m.getEspecie();

                // LA SOLUCIÓN: Extraer los datos del objeto Dueno anidado
                if (m.getDueno() != null) {
                    fila[3] = m.getDueno().getDni();          // Columna DNI Dueño
                    fila[4] = m.getDueno().getNombre();       // Columna Nombre Dueño
                } else {
                    fila[3] = "Sin DNI";
                    fila[4] = "Sin Dueño";
                }

                tabla.addRow(fila); // Añade la fila a tu JTable
            }
        }

    }

    private void actualizarTablaDuenos() {
        DefaultTableModel tabla = (DefaultTableModel) vistaDuenos.modeloTabla;
        tabla.setRowCount(0);
        NodoDueno temp = modeloDuenos.getInicio();
        while (temp != null) {
            tabla.addRow(new Object[]{temp.dato.getDni(), temp.dato.getNombre()});
            temp = temp.siguiente;
        }
    }

    private void eliminarDueno() {
        if (modeloDuenos.eliminar(vistaDuenos.txtDniBuscar.getText())) {
            actualizarTablaDuenos();
            JOptionPane.showMessageDialog(null, "Eliminado.");
        }
    }

    private void limpiarCampos() {
        vistaRegistro.txtId.setText("");
        vistaRegistro.txtNombre.setText("");
        vistaRegistro.txtDniDueno.setText("");
        vistaRegistro.txtNombreDueno.setText("");
        vistaRegistro.txtEspecie.setText("");
        vistaRegistro.txtBuscarId.setText("");
    }

    private void generarDatosAleatorios() {
        // 1. Bancos de datos de prueba
        String[] nombresMascotas = {"Luna", "Max", "Rocky", "Coco", "Toby", "Simba", "Bella", "Lucas"};
        String[] especies = {"Perro", "Gato", "Loro", "Conejo", "Hámster"};
        String[] nombresDuenos = {"Carlos", "Ana", "Luis", "Maria", "Pedro", "Sofia", "Juan", "Elena"};

        java.util.Random random = new java.util.Random();

        // 2. Bucle para insertar masivamente
        for (int i = 0; i < 10000; i++) {
            int id = 1000 + i; // IDs secuenciales únicos (evita duplicados)
            String dni = String.valueOf(10000000 + random.nextInt(90000000)); // DNI aleatorio de 8 dígitos
            String nomM = nombresMascotas[random.nextInt(nombresMascotas.length)];
            String esp = especies[random.nextInt(especies.length)];
            String nomD = nombresDuenos[random.nextInt(nombresDuenos.length)];

            // 3. Crear objetos e insertar en los modelos
            Dueno d = new Dueno(dni, nomD);
            Mascota m = new Mascota(id, nomM, esp, d);

            modeloDuenos.insertar(d);
            modeloPacientes.insertar(m);
        }

        // 4. Refrescar la tabla gráfica
        actualizarTablaMascotas();
        actualizarTablaDuenos();
        JOptionPane.showMessageDialog(null, "¡10,000 registros generados exitosamente!");
    }

    private void botonBurbujaActionPerformed() {
        long tiempoInicio = System.currentTimeMillis();
        modeloPacientes.ordenarPorBurbuja();
        long tiempoFin = System.currentTimeMillis();
        long tiempoTotal = tiempoFin - tiempoInicio;

        actualizarTablaMascotas();
        JOptionPane.showMessageDialog(null, "Burbuja tardó: " + tiempoTotal + " ms", "Tiempo de Ordenamiento", JOptionPane.INFORMATION_MESSAGE);
    }

    private void botonInsercionActionPerformed() {
        long tiempoInicio = System.currentTimeMillis();
        modeloPacientes.ordenarPorInsercion();
        long tiempoFin = System.currentTimeMillis();
        long tiempoTotal = tiempoFin - tiempoInicio;

        actualizarTablaMascotas();
        JOptionPane.showMessageDialog(null, "Inserción tardó: " + tiempoTotal + " ms", "Tiempo de Ordenamiento", JOptionPane.INFORMATION_MESSAGE);
    }

    private void botonSeleccionActionPerformed() {
        long tiempoInicio = System.currentTimeMillis();
        modeloPacientes.ordenarPorSeleccion();
        long tiempoFin = System.currentTimeMillis();
        long tiempoTotal = tiempoFin - tiempoInicio;

        actualizarTablaMascotas();
        JOptionPane.showMessageDialog(null, "Selección tardó: " + tiempoTotal + " ms", "Tiempo de Ordenamiento", JOptionPane.INFORMATION_MESSAGE);
    }

    private void eliminarTodo() {
        // 1. Reiniciar las estructuras en memoria (Pone los índices a 0 o vacía los nodos)
        // Asegúrate de tener un método para reiniciar o simplemente vuelve a instanciarlos:
        modeloPacientes = new ArregloPacientes(10000);
        modeloDuenos = new ListaEnlazada(); // O la inicialización de tu lista enlazada

        // 2. Refrescar las tablas para que queden totalmente en blanco
        actualizarTablaMascotas();
        actualizarTablaDuenos();

        JOptionPane.showMessageDialog(null, "¡Se eliminaron todos los registros de la memoria!", "Sistema Limpio", JOptionPane.INFORMATION_MESSAGE);
    }

    private void botonBusquedaBinariaActionPerformed() {
        try {
            // 1. Pedir el ID a buscar mediante una cajita flotante
            int idBuscar = Integer.parseInt(vistaRegistro.txtBuscarId.getText().trim());

            // 2. Medir el tiempo de la búsqueda
            long tiempoInicio = System.nanoTime(); // Usamos nanoSegundos porque la búsqueda binaria es ultra rápida
            int posicion = this.modeloPacientes.busquedaBinaria(idBuscar);
            long tiempoFin = System.nanoTime();
            long tiempoTotal = tiempoFin - tiempoInicio;

            // 3. Evaluar el resultado
            if (posicion != -1) {
                // Reemplaza 'getPaciente' o el método equivalente que tengas para obtener el objeto del arreglo
                Mascota m = this.modeloPacientes.getPaciente(posicion);
                JOptionPane.showMessageDialog(null, "¡Mascota encontrada en la posición " + posicion + "!\n"
                        + "Nombre: " + m.getNombre() + "\n"
                        + "Especie: " + m.getEspecie() + "\n"
                        + "Tiempo de búsqueda: " + tiempoTotal + " ns", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "La mascota con ID " + idBuscar + " no existe en el sistema.", "No encontrado", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese un número de ID válido.");
        }
    }

}
