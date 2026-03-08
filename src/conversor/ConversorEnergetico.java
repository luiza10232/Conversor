package conversor;

public class ConversorEnergetico extends ConversorGenerico {

    private static final double CARGA_PADRAO = 1.0; // 1 Coulomb

    public ConversorEnergetico() {
        super();
    }

    public ConversorEnergetico(double valorEntrada, String unidadeOrigem, 
                               String unidadeDestino, String usuario) {
        super(valorEntrada, unidadeOrigem, unidadeDestino, usuario);
    }

    @Override
    public void calcularConversao() {

        double resultado = 0;
        double valor = getValorEntrada();

        if (getUnidadeOrigem().equalsIgnoreCase("J") && getUnidadeDestino().equalsIgnoreCase("CAL")) {
            resultado = valor / 4.184;
        } else if (getUnidadeOrigem().equalsIgnoreCase("CAL") && getUnidadeDestino().equalsIgnoreCase("J")) {
            resultado = valor * 4.184;
        } else if (getUnidadeOrigem().equalsIgnoreCase("J") && getUnidadeDestino().equalsIgnoreCase("V")) {
            resultado = valor / CARGA_PADRAO; // V = J / C
        } else if (getUnidadeOrigem().equalsIgnoreCase("V") && getUnidadeDestino().equalsIgnoreCase("CAL")) {
            double joules = valor * CARGA_PADRAO;
            resultado = joules / 4.184;
        } else {
            System.out.println("Conversão inválida.");
        }

        setValorSaida(resultado);
    }
}
