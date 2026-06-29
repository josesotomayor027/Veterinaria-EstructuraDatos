/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import javax.swing.*;
import java.awt.Font;
import java.awt.Color;

public class FrmTriajePilas extends JFrame {
    public JTextArea txtHistorialClinico;
    public JButton btnPush, btnPop, btnPeek, btnSize, btnClear, btnVolver;
    public JTextArea txtAreaHistorialCompleto;

    public FrmTriajePilas() {
        setTitle("Módulo de Triaje - Estructura Pila (LIFO)");
        setSize(400, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblPila = new JLabel("MÓDULO DE TRIAJE (PILAS - LIFO)");
        lblPila.setFont(new Font("Arial", Font.BOLD, 14));
        lblPila.setBounds(30, 15, 300, 25);
        add(lblPila);

        // Campo de entrada de texto
        txtHistorialClinico = new JTextArea();
        JScrollPane sp1 = new JScrollPane(txtHistorialClinico);
        sp1.setBounds(30, 45, 320, 60);
        add(sp1);

        // Fila 1 de botones
        btnPush = new JButton("Agregar Consulta (Push)");
        btnPush.setBounds(30, 115, 320, 30);
        btnPush.setBackground(new Color(200, 230, 255));
        add(btnPush);

        // Fila 2 de botones
        btnPop = new JButton("Quitar Último (Pop)");
        btnPop.setBounds(30, 155, 155, 30);
        add(btnPop);

        btnPeek = new JButton("Ver Tope (Peek)");
        btnPeek.setBounds(195, 155, 155, 30);
        add(btnPeek);

        // Fila 3 de botones
        btnSize = new JButton("Ver Total (Size)");
        btnSize.setBounds(30, 195, 155, 30);
        add(btnSize);

        btnClear = new JButton("Vaciar Todo (Clear)");
        btnClear.setBounds(195, 195, 155, 30);
        add(btnClear);

        // Monitor del historial completo abajo
        JLabel lblHistorial = new JLabel("Historial Clínico de Consultas:");
        lblHistorial.setBounds(30, 240, 200, 25);
        add(lblHistorial);

        txtAreaHistorialCompleto = new JTextArea();
        txtAreaHistorialCompleto.setEditable(false);
        JScrollPane sp2 = new JScrollPane(txtAreaHistorialCompleto);
        sp2.setBounds(30, 265, 320, 150);
        add(sp2);

        // Botón Volver
        btnVolver = new JButton("Volver al Menú Principal");
        btnVolver.setBounds(30, 430, 320, 30);
        add(btnVolver);
    }
}

