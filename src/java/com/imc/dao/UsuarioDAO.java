/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.imc.dao;

import com.imc.model.Usuario;
import com.imc.util.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public boolean registrarUsuario(Usuario usuario) {

        String sql = """
                INSERT INTO usuarios
                (
                    nombre_completo,
                    nombre_usuario,
                    password,
                    edad,
                    sexo,
                    estatura
                )
                VALUES
                (
                    ?, ?, ?, ?, ?, ?
                )
                """;

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombreCompleto());
            ps.setString(2, usuario.getNombreUsuario());
            ps.setString(3, usuario.getPassword());
            ps.setInt(4, usuario.getEdad());
            ps.setString(5, usuario.getSexo());
            ps.setDouble(6, usuario.getEstatura());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error DAO: " + e.getMessage());

            return false;
        }
    }

    public boolean existeUsuario(String nombreUsuario) {

        String sql =
                "SELECT id_usuario FROM usuarios WHERE nombre_usuario = ?";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombreUsuario);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {

            System.out.println(
                    "Error al validar usuario: "
                    + e.getMessage());

            return false;
        }
    }

    public Usuario validarLogin(
            String nombreUsuario,
            String password) {

        String sql = """
                SELECT *
                FROM usuarios
                WHERE nombre_usuario = ?
                AND password = ?
                """;

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nombreUsuario);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(
                        rs.getInt("id_usuario"));
                usuario.setNombreCompleto(
                        rs.getString("nombre_completo"));
                usuario.setNombreUsuario(
                        rs.getString("nombre_usuario"));
                usuario.setPassword(
                        rs.getString("password"));
                usuario.setEdad(
                        rs.getInt("edad"));
                usuario.setSexo(
                        rs.getString("sexo"));
                usuario.setEstatura(
                        rs.getDouble("estatura"));
                usuario.setFechaRegistro(
                        rs.getTimestamp("fecha_registro"));

                return usuario;
            }
        } catch (SQLException e) {

            System.out.println(
                    "Error al validar login: "
                    + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}
