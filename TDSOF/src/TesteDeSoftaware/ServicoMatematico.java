package TesteDeSoftaware;
public class ServicoMatematico {
    private Calculadora calculadora;
    public ServicoMatematico(Calculadora calculadora) {
        this.calculadora = calculadora;
    }
    public int calcularExpressao(int x, int y, int z) {
        return calculadora.somar(calculadora.somar(x, y), z);
    }
    public int calcularExpressaoDois(int x, int y, int z) {
        return calculadora.subtracao(calculadora.subtracao(x, y), z);
    }
    public int calcularExpressaoTres(int x, int y, int z) {
        return calculadora.divisao(calculadora.divisao(x, y), z);
    }
    public int calcularExpressaoQuatro(int x, int y, int z) {
        return calculadora.multiplicar(calculadora.multiplicar(x, y), z);
    }
}
