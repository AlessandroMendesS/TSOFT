package TesteDeSoftaware;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;


public class CalculadoraTest {
     @Test
    public void testSomarNumerosPositivos() {
         Calculadora calc = new Calculadora();
         int resultado = calc.somar(2, 3);
         assertEquals(5, resultado, "A soma de 2 e 3 deve ser 5");
     }

     @Test
    public void testSomarComZero() {
         Calculadora calc = new Calculadora();
         int resultado = calc.somar(5,0);
         assertEquals(5, resultado, "A soma com zero deve manter o valor ");
     }
     @Test
     public void testMultiplicar() {
         Calculadora calc = new Calculadora();
         int resultado = calc.multiplicar(5,3);
         assertEquals(15, resultado, "A multiplicacao deve dar 15 ");
     }
    @Test
    public void testMultiplicarPorZero() {
        Calculadora calc = new Calculadora();
        int resultado = calc.multiplicar(5,0);
        assertEquals(0, resultado, "A multiplicacao deve dar 0 ");

    }
    @Test
    public void testSubtrair() {
        Calculadora calc = new Calculadora();
        int resultado = calc.subtracao(5,5);
        assertEquals(0, resultado, "A subtracap deve dar 0 ");
    }
    @Test
    public void testDivisao() {
        Calculadora calc = new Calculadora();
        int resultado = calc.divisao(5,5);
        assertEquals(1, resultado, "A divisao é para dar 1 ");
    }
    @Test
    public void testDivisaoPorNegativo() {
        Calculadora calc = new Calculadora();
        int resultado = calc.divisao(5,-1);
        assertEquals(-5, resultado, "A divisao nao é possivel ");
    }
    @Test
    public void testPotencia() {
        Calculadora calc = new Calculadora();
        int resultado = calc.potencia(2,3);
        assertEquals(8, resultado);
    }


}




