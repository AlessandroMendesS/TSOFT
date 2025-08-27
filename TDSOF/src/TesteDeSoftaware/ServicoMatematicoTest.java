package TesteDeSoftaware;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ServicoMatematicoTest {
    @Test
    public void testCalcularExpressaoSimples(){
        Calculadora mockCalculadora = new Calculadora();
        ServicoMatematico servico = new ServicoMatematico(mockCalculadora);

        int resultado = servico.calcularExpressao(2,3,5);
        assertEquals(10, resultado, "2+3+5 deve ser 10");

    }
    @Test
    public void testCalcularExpressaoSimplesSubtrair(){
        Calculadora mockCalculadora = new Calculadora();
        ServicoMatematico servico = new ServicoMatematico(mockCalculadora);

        int resultado = servico.calcularExpressaoDois(10,3,7);
        assertEquals(10, resultado, "10 - 3 - 7 deve ser 0");

    }
    @Test
    public void testCalcularExpressaoSimplesDividir(){
        Calculadora mockCalculadora = new Calculadora();
        ServicoMatematico servico = new ServicoMatematico(mockCalculadora);

        int resultado = servico.calcularExpressaoTres(10,2,5);
        assertEquals(1, resultado, "10 / 3 / 7 deve ser 1");

    }
    @Test
    public void testCalcularExpressaoSimplesMultiplicar(){
        Calculadora mockCalculadora = new Calculadora();
        ServicoMatematico servico = new ServicoMatematico(mockCalculadora);

        int resultado = servico.calcularExpressaoQuatro(10,2,5);
        assertEquals(100, resultado, "10 * 2 * 5 deve ser 100");

    }
}