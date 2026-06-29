/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;

public class FrmRegistroMascota extends JFrame {

    // Componentes para Datos de la Mascota
    public JTextField txtId, txtNombre, txtEspecie;

    // Componentes para Datos del Dueño (Integración Semana 10)
    public JTextField txtDniDueno, txtNombreDueno;

    // Botones de Acción y Algoritmos
    public JButton btnGuardar, btnBurbuja, btnInsercion, btnSeleccion, btnAleatorio, btnEliminarTodo;

    // Tabla y Modelo
    public JTable tblDatos;
    public DefaultTableModel modeloTabla;

    public JButton btnVolver;

    public JLabel lblContador;

    public JTextField txtBuscarId;
    public JButton btnBuscarBinario;

    public FrmRegistroMascota() {
        setTitle("Registro Integrado: Mascota + Dueño (Arreglos y Listas)");
        setSize(750, 650);//650, 520
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        // --- SECCIÓN: DATOS DE LA MASCOTA ---
        JLabel tituloM = new JLabel("DATOS DE LA MASCOTA");
        tituloM.setBounds(30, 10, 200, 25);
        tituloM.setForeground(Color.BLUE);
        add(tituloM);

        JLabel lblId = new JLabel("ID Mascota:");
        lblId.setBounds(30, 40, 100, 25);
        add(lblId);
        txtId = new JTextField();
        txtId.setBounds(130, 40, 150, 25);
        add(txtId);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 75, 100, 25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(130, 75, 150, 25);
        add(txtNombre);

        JLabel lblEspecie = new JLabel("Especie:");
        lblEspecie.setBounds(30, 110, 100, 25);
        add(lblEspecie);
        txtEspecie = new JTextField();
        txtEspecie.setBounds(130, 110, 150, 25);
        add(txtEspecie);

        btnAleatorio = new JButton("Generar 10k Datos");
        btnAleatorio.setBounds(400, 100, 135, 25); // Ajusta la posición (X, Y, Ancho, Alto) según tu diseño
        add(btnAleatorio);

        // --- SECCIÓN: DATOS DEL DUEÑO ---
        JLabel tituloD = new JLabel("DATOS DEL DUEÑO");
        tituloD.setBounds(30, 150, 200, 25);
        tituloD.setForeground(Color.RED);
        add(tituloD);

        JLabel lblDni = new JLabel("DNI Dueño:");
        lblDni.setBounds(30, 180, 100, 25);
        add(lblDni);
        txtDniDueno = new JTextField();
        txtDniDueno.setBounds(130, 180, 150, 25);
        add(txtDniDueno);

        JLabel lblNomD = new JLabel("Nombre:");
        lblNomD.setBounds(30, 215, 100, 25);
        add(lblNomD);
        txtNombreDueno = new JTextField();
        txtNombreDueno.setBounds(130, 215, 150, 25);
        add(txtNombreDueno);

        lblContador = new JLabel("Mascotas registradas: 0");
        lblContador.setBounds(30, 550, 200, 25); // 30, 445, 200, 25
        lblContador.setForeground(Color.DARK_GRAY);
        add(lblContador);

        // --- BOTONES ---
        btnGuardar = new JButton("GUARDAR TODO");
        btnGuardar.setBounds(400, 40, 280, 45); 
        btnGuardar.setBackground(new Color(200, 255, 200));
        add(btnGuardar);

        btnBurbuja = new JButton("Burbuja (Por Nombre)");
       btnBurbuja.setBounds(400, 140, 280, 25); 
        add(btnBurbuja);

        btnInsercion = new JButton("Inserción (Por Nombre)");
        btnInsercion.setBounds(400, 180, 280, 25);
        add(btnInsercion);

        btnSeleccion = new JButton("Selección (Por Nombre)");
        btnSeleccion.setBounds(400, 220, 280, 25); 
        add(btnSeleccion);

        btnEliminarTodo = new JButton("Eliminar Todo");
// Colócalo al lado o debajo del botón aleatorio. Ajusta X e Y si es necesario.
        btnEliminarTodo.setBounds(545, 100, 135, 25);
        add(btnEliminarTodo);

        btnVolver = new JButton("Volver al Menú");
        btnVolver.setBounds(400, 260, 280, 25);  
        add(btnVolver);

        JLabel lblBuscar = new JLabel("Buscar por ID:");
        lblBuscar.setBounds(30, 240, 100, 25);
        add(lblBuscar);

        txtBuscarId = new JTextField();
        txtBuscarId.setBounds(30, 265, 120, 25);
        add(txtBuscarId);

        btnBuscarBinario = new JButton("Búsqueda");
        btnBuscarBinario.setBounds(160, 265, 100, 25);
        btnBuscarBinario.setBackground(new Color(200, 220, 255));
        add(btnBuscarBinario);

        // --- TABLA ---
        // Añadimos columnas para el Dueño también
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Mascota", "Especie", "DNI Dueño", "Dueño"}, 0);
        tblDatos = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tblDatos);
        scroll.setBounds(30, 310, 700, 240);
        add(scroll);
    }
}
