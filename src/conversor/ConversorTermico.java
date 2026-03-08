package conversor;

public class ConversorTermico extends ConversorGenerico {

    public ConversorTermico() {
        super();
    }

    public ConversorTermico(double valorEntrada, String unidadeOrigem, 
                            String unidadeDestino, String usuario) {
        super(valorEntrada, unidadeOrigem, unidadeDestino, usuario);
    }

    @Override
    public void calcularConversao() {

        double resultado = 0;
        double valor = getValorEntrada();

        if (getUnidadeOrigem().equalsIgnoreCase("C") && getUnidadeDestino().equalsIgnoreCase("F")) {
            resultado = (valor * 9/5) + 32;
        } else if (getUnidadeOrigem().equalsIgnoreCase("C") && getUnidadeDestino().equalsIgnoreCase("K")) {
            resultado = valor + 273.15;
        } else if (getUnidadeOrigem().equalsIgnoreCase("F") && getUnidadeDestino().equalsIgnoreCase("C")) {
            resultado = (valor - 32) * 5/9;
        } else if (getUnidadeOrigem().equalsIgnoreCase("K") && getUnidadeDestino().equalsIgnoreCase("F")) {
            resultado = (valor - 273.15) * 9/5 + 32;
        } else {
            System.out.println("Conversão inválida.");
        }

        setValorSaida(resultado);
    }
}