/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.imc.dao;

import com.imc.model.RegistroIMC;
import com.imc.util.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RegistroIMCDAO {

    public boolean guardarRegistro(RegistroIMC registro) {

        String sql = """
                INSERT INTO registros_imc
                (
                    id_usuario,
                    peso,
                    imc,
                    categoria
                )
                VALUES
                (
                    ?, ?, ?, ?
                )
                """;
        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, registro.getIdUsuario());
            ps.setDouble(2, registro.getPeso());
            ps.setDouble(3, registro.getImc());
            ps.setString(4, registro.getCategoria());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<RegistroIMC> listarHistorial(int idUsuario) {
        List<RegistroIMC> lista = new ArrayList<>();
        String sql = """
                SELECT *
                FROM registros_imc
                WHERE id_usuario = ?
                ORDER BY fecha_medicion DESC
                """;

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                RegistroIMC registro = new RegistroIMC();
                registro.setIdRegistro(
                        rs.getInt("id_registro"));
                registro.setIdUsuario(
                        rs.getInt("id_usuario"));
                registro.setPeso(
                        rs.getDouble("peso"));
                registro.setImc(
                        rs.getDouble("imc"));
                registro.setCategoria(
                        rs.getString("categoria"));
                registro.setFechaMedicion(
                        rs.getTimestamp("fecha_medicion"));
                lista.add(registro);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
