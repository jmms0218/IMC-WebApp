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
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String nombreUsuario =
                request.getParameter("nombreUsuario");
        String password =
                request.getParameter("password");
        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuario =
                dao.validarLogin(
                        nombreUsuario,
                        password);

        if (usuario != null) {

            HttpSession session =
                    request.getSession();
            session.setAttribute(
                    "usuario",
                    usuario);
            response.sendRedirect(
                    "principal.jsp");

        } else {

            request.setAttribute(
                    "mensaje",
                    "Usuario o contraseña incorrectos");
            request.getRequestDispatcher(
                    "login.jsp")
                    .forward(request, response);
        }
    }
}
