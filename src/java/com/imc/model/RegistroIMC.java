/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.imc.model;

import java.sql.Timestamp;
import java.io.Serializable;

public class RegistroIMC implements Serializable {

    private int idRegistro;
    private int idUsuario;
    private double peso;
    private double imc;
    private String categoria;
    private Timestamp fechaMedicion;

    public RegistroIMC() {
    }
    public int getIdRegistro() {
        return idRegistro;
    }
    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }
    public int getIdUsuario() {
        return idUsuario;
    }
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }
    public double getImc() {
        return imc;
    }
    public void setImc(double imc) {
        this.imc = imc;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public Timestamp getFechaMedicion() {
        return fechaMedicion;
    }
    public void setFechaMedicion(Timestamp fechaMedicion) {
        this.fechaMedicion = fechaMedicion;
    }
}
