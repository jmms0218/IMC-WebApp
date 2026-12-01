/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.imc.rest;

import com.imc.dao.RegistroIMCDAO;
import com.imc.model.RegistroIMC;
import java.util.List;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/historial")
public class HistorialResource {

    @GET
    @Path("/{idUsuario}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<RegistroIMC> getHistorial(
            @PathParam("idUsuario")
            int idUsuario) {
        RegistroIMCDAO dao =
                new RegistroIMCDAO();
        return dao.listarHistorial(
                idUsuario);
    }
}
