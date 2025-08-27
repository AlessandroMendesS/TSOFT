package TesteDeSoftaware;

public class SistemaCompleto {
    private ServicoMatematico servico;

    public SistemaCompleto() {
        this.servico = new ServicoMatematico(new Calculadora());
    }

    public int realizarCalculoComplexo(int a, int b, int c) {
        return servico.calcularExpressao(a, b, c);
    }
    public int realizarCalculoComplexoSubtrair(int a, int b, int c) {
        return servico.calcularExpressaoDois(a, b, c);
    }
    public int realizarCalculoComplexoMultiplicar(int a, int b, int c) {
        return servico.calcularExpressaoQuatro(a, b, c);
    }
    public int realizarCalculoComplexoDivisao(int a, int b, int c) {
        return servico.calcularExpressaoTres(a, b, c);
    }
}
