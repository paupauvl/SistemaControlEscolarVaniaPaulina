package sistemacontrolescolar;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class Sistemacontrolescolar extends JFrame {

    JPanel panel;

    JLabel titulo;

    JLabel lblNombre;
    JLabel lblMatricula;
    JLabel lblCarrera;

    JTextField txtNombre;
    JTextField txtMatricula;
    JTextField txtCarrera;

    JButton btnGuardar;
    JButton btnEliminar;

    JTable tabla;

    JScrollPane scroll;

    DefaultTableModel modelo;

    EstudianteDAO dao = new EstudianteDAO();

    public Sistemacontrolescolar(){

        setTitle("Sistema Escolar");

        setSize(900,600);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(null);

        getContentPane().setBackground(
                new Color(20,20,20)
        );

        titulo = new JLabel(
                "SISTEMA CONTROL ESCOLAR"
        );

        titulo.setForeground(Color.CYAN);

        titulo.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        titulo.setBounds(220,20,500,40);

        add(titulo);

        panel = new JPanel();

        panel.setLayout(null);

        panel.setBackground(
                new Color(40,40,40)
        );

        panel.setBounds(30,90,300,420);

        add(panel);

        lblNombre = new JLabel("Nombre");

        lblNombre.setForeground(Color.WHITE);

        lblNombre.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        lblNombre.setBounds(20,30,100,30);

        panel.add(lblNombre);

        txtNombre = new JTextField();

        txtNombre.setBounds(20,60,240,35);

        panel.add(txtNombre);

        lblMatricula = new JLabel("Matrícula");

        lblMatricula.setForeground(Color.WHITE);

        lblMatricula.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        lblMatricula.setBounds(20,120,100,30);

        panel.add(lblMatricula);

        txtMatricula = new JTextField();

        txtMatricula.setBounds(20,150,240,35);

        panel.add(txtMatricula);

        lblCarrera = new JLabel("Carrera");

        lblCarrera.setForeground(Color.WHITE);

        lblCarrera.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        lblCarrera.setBounds(20,210,100,30);

        panel.add(lblCarrera);

        txtCarrera = new JTextField();

        txtCarrera.setBounds(20,240,240,35);

        panel.add(txtCarrera);

        btnGuardar = new JButton("Guardar");

        btnGuardar.setBounds(70,310,150,40);

        btnGuardar.setBackground(
                new Color(0,153,255)
        );

        btnGuardar.setForeground(Color.WHITE);

        btnGuardar.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        panel.add(btnGuardar);

        btnEliminar = new JButton("Eliminar");

        btnEliminar.setBounds(70,370,150,40);

        btnEliminar.setBackground(
                new Color(255,51,51)
        );

        btnEliminar.setForeground(Color.WHITE);

        btnEliminar.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        panel.add(btnEliminar);

        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Matrícula");
        modelo.addColumn("Carrera");

        tabla = new JTable(modelo);

        tabla.setRowHeight(30);

        tabla.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        scroll = new JScrollPane(tabla);

        scroll.setBounds(370,100,480,350);

        add(scroll);

        btnGuardar.addActionListener(
                new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                guardar();
            }
        });

        btnEliminar.addActionListener(
                new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                eliminar();
            }
        });

        cargarTabla();

        setLocationRelativeTo(null);
    }

    public void guardar(){

        Estudiante e = new Estudiante();

        e.setNombre(
                txtNombre.getText()
        );

        e.setMatricula(
                txtMatricula.getText()
        );

        e.setCarrera(
                txtCarrera.getText()
        );

        dao.guardar(e);

        cargarTabla();

        JOptionPane.showMessageDialog(
                null,
                "Estudiante guardado 😎"
        );

        limpiar();
    }

    public void cargarTabla(){

        modelo.setRowCount(0);

        for(Estudiante e : dao.obtenerLista()){

            Object fila[] = {

                    e.getId(),
                    e.getNombre(),
                    e.getMatricula(),
                    e.getCarrera()
            };

            modelo.addRow(fila);
        }
    }

    public void eliminar(){

        int fila = tabla.getSelectedRow();

        if(fila >= 0){

            int id =
                    Integer.parseInt(
                    modelo.getValueAt(
                            fila,
                            0
                    ).toString()
            );

            dao.eliminar(id);

            cargarTabla();

            JOptionPane.showMessageDialog(
                    null,
                    "Estudiante eliminado"
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Selecciona una fila"
            );
        }
    }

    public void limpiar(){

        txtNombre.setText("");

        txtMatricula.setText("");

        txtCarrera.setText("");
    }

    public static void main(String[] args) {

        Sistemacontrolescolar v =
                new Sistemacontrolescolar();

        v.setVisible(true);
    }
}