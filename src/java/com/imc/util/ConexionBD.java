/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.imc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
        "jdbc:mysql://localhost:3306/imc_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Monterrey";
    private static final String USER = "root";
    private static final String PASSWORD = "Me24598m@";
    public static Connection getConnection() {

        Connection cn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );
            System.out.println(
                "Conexion exitosa a MySQL"
            );
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            System.out.println(
                "Error de conexion: "
                + e.getMessage()
            );
        }
        return cn;
    }
}
