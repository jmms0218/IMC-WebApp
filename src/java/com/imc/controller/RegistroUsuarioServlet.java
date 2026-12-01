/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.imc.controller;

import com.imc.dao.UsuarioDAO;
import com.imc.model.Usuario;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegistroUsuarioServlet")
public class RegistroUsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        String nombreCompleto =
                request.getParameter("nombreCompleto");
        String nombreUsuario =
                request.getParameter("nombreUsuario");
        String password =
                request.getParameter("password");
        int edad =
                Integer.parseInt(
                        request.getParameter("edad"));
        String sexo =
                request.getParameter("sexo");
        double estatura =
                Double.parseDouble(
                        request.getParameter("estatura"));
        if (edad < 15) {

            request.setAttribute(
                    "mensaje",
                    "La edad mínima es 15 años");
            request.getRequestDispatcher(
                    "registro.jsp")
                    .forward(request, response);
            return;
        }
        if (estatura < 1.0 || estatura > 2.5) {
            request.setAttribute(
                    "mensaje",
                    "La estatura debe estar entre 1.0 y 2.5 metros");
            request.getRequestDispatcher(
                    "registro.jsp")
                    .forward(request, response);
            return;
        }
        UsuarioDAO dao = new UsuarioDAO();
        if (dao.existeUsuario(nombreUsuario)) {
            request.setAttribute(
                    "mensaje",
                    "El usuario ya existe");
            request.getRequestDispatcher(
                    "registro.jsp")
                    .forward(request, response);
            return;
        }
        Usuario usuario = new Usuario();
        usuario.setNombreCompleto(nombreCompleto);
        usuario.setNombreUsuario(nombreUsuario);
        usuario.setPassword(password);
        usuario.setEdad(edad);
        usuario.setSexo(sexo);
        usuario.setEstatura(estatura);
        boolean registrado =
                dao.registrarUsuario(usuario);
        if (registrado) {
            response.sendRedirect("login.jsp");
        } else {
            request.setAttribute(
                    "mensaje",
                    "Error al registrar usuario");
            request.getRequestDispatcher(
                    "registro.jsp")
                    .forward(request, response);
        }
    }
}
