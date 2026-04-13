package org.example;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculadoraTest {

    @Test
    public void testSuma() {
        assertEquals(8, Calculadora.suma(5, 3));
    }

    @Test
    public void testResta() {
        assertEquals(6, Calculadora.resta(10, 4));
    }
}