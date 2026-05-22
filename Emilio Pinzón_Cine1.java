PROYECTO NETBEANS JAVA + MYSQL
TABLA estudio_cine
ARQUITECTURA MVC

====================================================
ESTRUCTURA DEL PROYECTO
====================================================

src/
│
├── controller/
│   └── EstudioController.java
│
├── model/
│   ├── Conexion.java
│   └── EstudioCine.java
│
├── view/
│   └── FrmEstudioCine.java
│
└── main/
    └── Main.java

====================================================
1. SCRIPT MYSQL
====================================================

CREATE DATABASE cine_in4cm;
USE cine_in4cm;

CREATE TABLE estudio_cine(
    id_estudio INT AUTO_INCREMENT PRIMARY KEY,
    nombre_estudio VARCHAR(100),
    pais VARCHAR(100),
    sede_central VARCHAR(100)
);

INSERT INTO estudio_cine(nombre_estudio, pais, sede_central)
VALUES
('Marvel Studios', 'Estados Unidos', 'California'),
('Pixar Animation', 'Estados Unidos', 'Emeryville'),
('Studio Ghibli', 'Japon', 'Tokio');

====================================================
2. CONEXION.JAVA
====================================================

package model;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    Connection conectar = null;

    public Connection conectar() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conectar = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/cine_in4cm",
                    "root",
                    "1234"
            );

            System.out.println("Conexion exitosa");

        } catch (Exception e) {
            System.out.println("Error de conexion");
            e.printStackTrace();
        }

        return conectar;
    }
}

====================================================
3. ESTUDIOCINE.JAVA
====================================================

package model;

public class EstudioCine {

    private int id_estudio;
    private String nombre_estudio;
    private String pais;
    private String sede_central;

    public EstudioCine() {
    }

    public EstudioCine(int id_estudio, String nombre_estudio, String pais, String sede_central) {
        this.id_estudio = id_estudio;
        this.nombre_estudio = nombre_estudio;
        this.pais = pais;
        this.sede_central = sede_central;
    }

    public int getId_estudio() {
        return id_estudio;
    }

    public void setId_estudio(int id_estudio) {
        this.id_estudio = id_estudio;
    }

    public String getNombre_estudio() {
        return nombre_estudio;
    }

    public void setNombre_estudio(String nombre_estudio) {
        this.nombre_estudio = nombre_estudio;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getSede_central() {
        return sede_central;
    }

    public void setSede_central(String sede_central) {
        this.sede_central = sede_central;
    }
}

====================================================
4. ESTUDIOCONTROLLER.JAVA
====================================================

package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.Conexion;

public class EstudioController {

    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public void mostrarEstudios(JTable tabla) {

        String sql = "SELECT * FROM estudio_cine";

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Nombre Estudio");
        modelo.addColumn("Pais");
        modelo.addColumn("Sede Central");

        tabla.setModel(modelo);

        try {

            con = cn.conectar();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while(rs.next()) {

                Object fila[] = new Object[4];

                fila[0] = rs.getInt("id_estudio");
                fila[1] = rs.getString("nombre_estudio");
                fila[2] = rs.getString("pais");
                fila[3] = rs.getString("sede_central");

                modelo.addRow(fila);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

====================================================
5. FRMESTUDIOCINE.JAVA
====================================================

package view;

import controller.EstudioController;

public class FrmEstudioCine extends javax.swing.JFrame {

    EstudioController controlador = new EstudioController();

    public FrmEstudioCine() {
        initComponents();
        controlador.mostrarEstudios(tblEstudios);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblEstudios = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblEstudios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {}
        ));

        jScrollPane1.setViewportView(tblEstudios);

        jLabel1.setText("TABLA ESTUDIO_CINE");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }

    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblEstudios;
}

====================================================
6. MAIN.JAVA
====================================================

package main;

import view.FrmEstudioCine;

public class Main {

    public static void main(String[] args) {

        FrmEstudioCine formulario = new FrmEstudioCine();
        formulario.setVisible(true);
        formulario.setLocationRelativeTo(null);
    }
}

====================================================
7. AGREGAR JDBC EN NETBEANS
====================================================

1. Descargar MySQL Connector J.

2. En NetBeans:

Libraries -> Add JAR/Folder

3. Seleccionar:

mysql-connector-j-9.x.x.jar

====================================================
8. RESULTADO
====================================================

El programa mostrará una JTable conectada a MySQL mostrando los datos de la tabla estudio_cine usando arquitectura MVC.

