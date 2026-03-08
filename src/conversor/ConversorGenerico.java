package conversor;
import java.time.LocalDateTime;

public class ConversorGenerico {

    private double valorEntrada;
    private double valorSaida;
    private String unidadeOrigem;
    private String unidadeDestino;
    private LocalDateTime dataHora;
    private String usuario;

    // Construtor vazio
    public ConversorGenerico() {
    }

    // Construtor com argumentos
    public ConversorGenerico(double valorEntrada, String unidadeOrigem, 
                              String unidadeDestino, String usuario) {
        this.valorEntrada = valorEntrada;
        this.unidadeOrigem = unidadeOrigem;
        this.unidadeDestino = unidadeDestino;
        this.usuario = usuario;
        this.dataHora = LocalDateTime.now();
    }

    // Método que será sobrescrito (Polimorfismo)
    public void calcularConversao() {
        System.out.println("Conversão genérica.");
    }

    // Getters e Setters
    public double getValorEntrada() { return valorEntrada; }
    public void setValorEntrada(double valorEntrada) { this.valorEntrada = valorEntrada; }

    public double getValorSaida() { return valorSaida; }
    public void setValorSaida(double valorSaida) { this.valorSaida = valorSaida; }

    public String getUnidadeOrigem() { return unidadeOrigem; }
    public void setUnidadeOrigem(String unidadeOrigem) { this.unidadeOrigem = unidadeOrigem; }

    public String getUnidadeDestino() { return unidadeDestino; }
    public void setUnidadeDestino(String unidadeDestino) { this.unidadeDestino = unidadeDestino; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    @Override
    public String toString() {
        return "Usuário: " + usuario +
                " | " + valorEntrada + " " + unidadeOrigem +
                " = " + valorSaida + " " + unidadeDestino +
                " | Data: " + dataHora;
    }
}