/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import javax.swing.*;
import java.awt.Font;
import java.awt.Color;

public class FrmTurnosColas extends JFrame {
    public JTextField txtNombreBanio;
    public JButton btnEncolarBanio, btnAtenderBanio, btnVolver;
    public JList<String> listaEsperaBanio;
    public DefaultListModel<String> modeloListaBanio;

    public FrmTurnosColas() {
        setTitle("Control de Turnos - Estructura Cola (FIFO)");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblCola = new JLabel("TURNOS PARA BAÑO Y CORTE (COLAS)");
        lblCola.setFont(new Font("Arial", Font.BOLD, 14));
        lblCola.setBounds(30, 15, 320, 25);
        add(lblCola);

        JLabel lblPerro = new JLabel("Nombre de Mascota:");
        lblPerro.setBounds(30, 55, 130, 25);
        add(lblPerro);

        txtNombreBanio = new JTextField();
        txtNombreBanio.setBounds(160, 55, 190, 25);
        add(txtNombreBanio);

        btnEncolarBanio = new JButton("Registrar Turno (Enqueue)");
        btnEncolarBanio.setBounds(30, 95, 320, 35);
        btnEncolarBanio.setBackground(new Color(210, 255, 210));
        add(btnEncolarBanio);

        // Lista de visualización intermedia
        JLabel lblLista = new JLabel("Lista de espera actual:");
        lblLista.setBounds(30, 145, 200, 25);
        add(lblLista);

        modeloListaBanio = new DefaultListModel<>();
        listaEsperaBanio = new JList<>(modeloListaBanio);
        JScrollPane scroll = new JScrollPane(listaEsperaBanio);
        scroll.setBounds(30, 170, 320, 140);
        add(scroll);

        btnAtenderBanio = new JButton("Atender Siguiente (Dequeue)");
        btnAtenderBanio.setBounds(30, 325, 320, 35);
        add(btnAtenderBanio);

        btnVolver = new JButton("Volver al Menú Principal");
        btnVolver.setBounds(30, 375, 320, 30);
        add(btnVolver);
    }
}

