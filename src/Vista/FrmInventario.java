/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;

public class FrmInventario extends JFrame {

    public JTextField txtCodigo, txtNombreProd, txtPrecio, txtBuscarCodigo;
    public JButton btnInsertarFinal, btnInsertarInicio, btnEliminarInicio, btnEliminarFinal, btnBuscarProd, btnVolver;
    public JTable tblProductos;
    public DefaultTableModel modeloTabla;

    public FrmInventario() {
        setTitle("Módulo 5: Inventario - Estructura Lista Doble (Semana 7)");
        setSize(580, 520); // Ajustamos el tamaño
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblTit = new JLabel("INVENTARIO DE MEDICINAS (LISTA DOBLE)");
        lblTit.setBounds(140, 15, 300, 25);
        add(lblTit);

        // Campos de Registro
        JLabel lblC = new JLabel("Código:");
        lblC.setBounds(30, 55, 80, 25);
        add(lblC);
        txtCodigo = new JTextField();
        txtCodigo.setBounds(110, 55, 120, 25);
        add(txtCodigo);

        JLabel lblN = new JLabel("Medicina:");
        lblN.setBounds(30, 90, 80, 25);
        add(lblN);
        txtNombreProd = new JTextField();
        txtNombreProd.setBounds(110, 90, 120, 25);
        add(txtNombreProd);

        JLabel lblP = new JLabel("Precio S/.:");
        lblP.setBounds(30, 125, 80, 25);
        add(lblP);
        txtPrecio = new JTextField();
        txtPrecio.setBounds(110, 125, 120, 25);
        add(txtPrecio);

        // --- BOTONES DE INSERCIÓN ---
        btnInsertarFinal = new JButton("Insertar al Final");
        btnInsertarFinal.setBounds(30, 165, 140, 25);
        add(btnInsertarFinal);

        btnInsertarInicio = new JButton("Insertar al Inicio");
        btnInsertarInicio.setBounds(180, 165, 140, 25);
        btnInsertarInicio.setBackground(new Color(220, 240, 255));
        add(btnInsertarInicio);

        btnEliminarInicio = new JButton("Eliminar Inicio");
        btnEliminarInicio.setBounds(30, 200, 140, 25);
        btnEliminarInicio.setBackground(new Color(255, 220, 220));
        add(btnEliminarInicio);

        btnEliminarFinal = new JButton("Eliminar Final");
        btnEliminarFinal.setBounds(180, 200, 140, 25);
        btnEliminarFinal.setBackground(new Color(255, 220, 220));
        add(btnEliminarFinal);

        JLabel lblB = new JLabel("Buscar Código:");
        lblB.setBounds(350, 55, 100, 25);
        add(lblB);

        txtBuscarCodigo = new JTextField();
        txtBuscarCodigo.setBounds(350, 85, 200, 25);
        add(txtBuscarCodigo);

        btnBuscarProd = new JButton("Buscar Medicina");
        btnBuscarProd.setBounds(350, 120, 200, 30);
        add(btnBuscarProd);

        btnVolver = new JButton("Volver al Menú");
        btnVolver.setBounds(350, 195, 200, 30);
        add(btnVolver);

        // Tabla desplazada más abajo
        modeloTabla = new DefaultTableModel(new Object[]{"Código", "Descripción", "Precio"}, 0);
        tblProductos = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tblProductos);
        scroll.setBounds(30, 250, 500, 200);
        add(scroll);
    }
}
