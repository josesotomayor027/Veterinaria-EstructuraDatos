/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Vista.*;
import Controlador.VeterinariaControler;

public class Main {

    public static void main(String[] args) {
        // 1. Inicializamos las 5 ventanas independientes
        FrmMenuPrincipal vistaMenu = new FrmMenuPrincipal();
        FrmRegistroMascota vistaRegistro = new FrmRegistroMascota();
        FrmGestionDuenos vistaDuenos = new FrmGestionDuenos();
        FrmTriajePilas vistaPilas = new FrmTriajePilas();
        FrmTurnosColas vistaColas = new FrmTurnosColas();
        FrmInventario vistaInventario = new FrmInventario(); // Quinta vista

        // 2. Pasamos las 6 vistas al Controlador central
        VeterinariaControler controler = new VeterinariaControler(vistaMenu, vistaRegistro, vistaDuenos, vistaPilas, vistaColas, vistaInventario);

        // 3. Listeners del Menú Principal
        vistaMenu.btnModuloMascotas.addActionListener(e -> {
            vistaRegistro.setVisible(true);
            vistaRegistro.setLocationRelativeTo(null);
        });

        vistaMenu.btnModuloDuenos.addActionListener(e -> {
            vistaDuenos.setVisible(true);
            vistaDuenos.setLocationRelativeTo(null);
        });

        vistaMenu.btnTriajePilas.addActionListener(e -> {
            vistaPilas.setVisible(true);
            vistaPilas.setLocationRelativeTo(null);
        });

        vistaMenu.btnTurnosColas.addActionListener(e -> {
            vistaColas.setVisible(true);
            vistaColas.setLocationRelativeTo(null);
        });

        // Evento para abrir el Inventario de Medicinas
        vistaMenu.btnInventario.addActionListener(e -> {
            vistaInventario.setVisible(true);
            vistaInventario.setLocationRelativeTo(null);
        });

        vistaMenu.btnSalir.addActionListener(e -> System.exit(0));

        // 4. Mostrar inicio
        vistaMenu.setVisible(true);
        vistaMenu.setLocationRelativeTo(null);
    }
}




