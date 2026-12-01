/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.imc.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IMCTest {

    @Test
    public void calcularIMC() {

        double peso = 80;
        double altura = 1.75;

        double resultado = peso / (altura * altura);

        assertEquals(26.12, resultado, 0.1);
    }

}
