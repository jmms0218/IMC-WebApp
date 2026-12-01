/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.imc.controller;

import com.imc.dao.RegistroIMCDAO;
import com.imc.model.RegistroIMC;
import com.imc.model.Usuario;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CalculoIMCServlet")
public class CalculoIMCServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Usuario usuario =
                (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        double peso =
                Double.parseDouble(
                        request.getParameter("peso"));
        if (peso <= 0) {
            request.setAttribute(
                    "mensaje",
                    "El peso debe ser mayor que cero");
            request.getRequestDispatcher(
                    "principal.jsp")
                    .forward(request, response);
            return;
        }
        double estatura = usuario.getEstatura();
        double imc =
                peso / (estatura * estatura);
        String categoria;
        if (imc < 18.5) {
            categoria = "Bajo peso";
        } else if (imc < 25) {
            categoria = "Peso normal";
        } else if (imc < 30) {
            categoria = "Sobrepeso";
        } else {
            categoria = "Obesidad";
        }
        RegistroIMC registro =
                new RegistroIMC();
        registro.setIdUsuario(
                usuario.getIdUsuario());
        registro.setPeso(peso);
        registro.setImc(imc);
        registro.setCategoria(categoria);
        RegistroIMCDAO dao =
                new RegistroIMCDAO();
        dao.guardarRegistro(registro);
        request.setAttribute(
                "imc",
                String.format("%.2f", imc));
        request.setAttribute(
                "categoria",
                categoria);
        request.getRequestDispatcher(
                "resultado.jsp")
                .forward(request, response);
    }
}
