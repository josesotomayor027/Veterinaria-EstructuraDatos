package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Font;

public class FrmGestionDuenos extends JFrame {

    // Componentes para la gestión
    public JTextField txtDniBuscar;
    public JButton btnEliminarDueno, btnVolver;

    // Botones de la Semana 3 (Ordenamiento Avanzado)
    public JButton btnMerge, btnQuick, btnShell;

    // Tabla y Modelo
    public JTable tblDuenos;
    public DefaultTableModel modeloTabla;

    public FrmGestionDuenos() {
        setTitle("Reporte de Dueños - Lista Enlazada ");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        // Título
        JLabel lblTitulo = new JLabel("GESTIÓN DINÁMICA DE DUEÑOS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setBounds(150, 10, 300, 25);
        add(lblTitulo);

        // Sección de Eliminación
        JLabel lblDni = new JLabel("DNI para eliminar:");
        lblDni.setBounds(30, 50, 120, 25);
        add(lblDni);

        txtDniBuscar = new JTextField();
        txtDniBuscar.setBounds(150, 50, 150, 25);
        add(txtDniBuscar);

        btnEliminarDueno = new JButton("Eliminar Nodo");
        btnEliminarDueno.setBounds(310, 50, 130, 25);
        btnEliminarDueno.setBackground(new Color(255, 200, 200));
        add(btnEliminarDueno);

        btnVolver = new JButton("Volver");
        btnVolver.setBounds(450, 50, 100, 25);
        add(btnVolver);

        // --- SECCIÓN SEMANA 3: ORDENAMIENTO AVANZADO ---
        JLabel lblOrden = new JLabel("Algoritmos de Ordenamiento :");
        lblOrden.setBounds(30, 95, 300, 25);
        add(lblOrden);

        btnMerge = new JButton("Merge Sort");
        btnMerge.setBounds(30, 125, 160, 30);
        add(btnMerge);

        btnQuick = new JButton("Quick Sort");
        btnQuick.setBounds(205, 125, 160, 30);
        add(btnQuick);

        btnShell = new JButton("Shell Sort");
        btnShell.setBounds(380, 125, 160, 30);
        add(btnShell);

        // --- TABLA DE LA LISTA ENLAZADA ---
        modeloTabla = new DefaultTableModel(new Object[]{"DNI", "Nombre Completo"}, 0);
        tblDuenos = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tblDuenos);
        scroll.setBounds(30, 180, 520, 250);
        add(scroll);
    }
}
