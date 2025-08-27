package TesteDeSoftaware;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SistemaCompletoTest {
    @Test
    public void testSistemaCompleto() {
        SistemaCompleto sistema = new SistemaCompleto();
        int resultado = sistema.realizarCalculoComplexo(2,2,2);
        assertEquals(6, resultado);
    }
    @Test
    public void testSistemaCompletoSubtrair() {
        SistemaCompleto sistema = new SistemaCompleto();
        int resultado = sistema.realizarCalculoComplexoSubtrair(10,2,2);
        assertEquals(6, resultado);
    }
    @Test
    public void testSistemaCompletoMultiplicar() {
        SistemaCompleto sistema = new SistemaCompleto();
        int resultado = sistema.realizarCalculoComplexoMultiplicar(10,2,2);
        assertEquals(0, resultado);
    }
    @Test
    public void testSistemaCompletoDivisao() {
        SistemaCompleto sistema = new SistemaCompleto();
        int resultado = sistema.realizarCalculoComplexoDivisao(10,2,5);
        assertEquals(1, resultado);
    }
}
