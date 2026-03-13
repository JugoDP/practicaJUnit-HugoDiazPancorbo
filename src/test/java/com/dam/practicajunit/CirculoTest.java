/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.dam.practicajunit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 *
 * @author "Hugo diaz pancorbo Tarefa 28"
 */
public class CirculoTest {
    
    public CirculoTest() {
    }

    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception {
    }

    @org.junit.jupiter.api.AfterEach
    public void tearDown() throws Exception {
    }
    
    @Test
    public void testConstructorVacio() {
    Circulo c = new Circulo();
    assertEquals(0, c.getRadio(), 0.0);
    }
    @Test
    public void testGetRadio() {
    Circulo c = new Circulo(5.0); 
    assertEquals(5.0, c.getRadio(), 0.0);
    }
    @Test
    public void testSetRadio() {
    Circulo c = new Circulo(5.0);
    c.setRadio(10.0); // Cambiamos el valor
    assertEquals(10.0, c.getRadio(), 0.0);
    }
    @Test
    public void testCalcularArea() {
    Circulo c = new Circulo(1.0);
    double esperado = Math.PI; 
    assertEquals(esperado, c.calcularArea(), 0.0);
    }
    @Test
    public void testCalcularPerimetro() {
    Circulo c = new Circulo(2.0);
    double esperado = 2 * Math.PI * 2.0; 
    assertEquals(esperado, c.calcularPerimetro(), 0.01);
    }
    @Test
    public void testMostrarRadio() {
    Circulo c = new Circulo(4.0);
    c.mostrarRadio(); 
    assertEquals(4.0, c.getRadio(), 0.0);
}
}
