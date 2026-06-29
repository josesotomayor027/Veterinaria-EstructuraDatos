/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import javax.swing.*;
import java.awt.Font;

public class FrmMenuPrincipal extends JFrame {
    public JButton btnModuloMascotas, btnModuloDuenos, btnTriajePilas, btnTurnosColas, btnInventario, btnSalir;

    public FrmMenuPrincipal() {
        setTitle("Sistema Veterinaria - MVC (Semanas 1-10)");
        setSize(320, 410); // Aumentamos el alto para el nuevo botón
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblTitulo = new JLabel("MENÚ VETERINARIA");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitulo.setBounds(80, 15, 200, 25);
        add(lblTitulo);

        btnModuloMascotas = new JButton("Registro de Mascotas");
        btnModuloMascotas.setBounds(50, 55, 200, 35);
        add(btnModuloMascotas);

        btnModuloDuenos = new JButton("Gestión de Dueños");
        btnModuloDuenos.setBounds(50, 105, 200, 35);
        add(btnModuloDuenos);

        btnTriajePilas = new JButton("Triaje Médico (Pilas)");
        btnTriajePilas.setBounds(50, 155, 200, 35);
        add(btnTriajePilas);

        btnTurnosColas = new JButton("Turnos Baño (Colas)");
        btnTurnosColas.setBounds(50, 205, 200, 35);
        add(btnTurnosColas);

        // --- NUEVO BOTÓN: MÓDULO 5 INVENTARIO (LISTA DOBLE) ---
        btnInventario = new JButton("Inventario (Lista Doble)");
        btnInventario.setBounds(50, 255, 200, 35);
        add(btnInventario);

        btnSalir = new JButton("Salir del Sistema");
        btnSalir.setBounds(55, 320, 190, 30);
        add(btnSalir);
    }
}


