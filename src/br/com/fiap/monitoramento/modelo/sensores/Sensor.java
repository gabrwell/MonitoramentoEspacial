package br.com.fiap.monitoramento.modelo.sensores;

public interface Sensor {
    double lerValor();
    boolean verificarFuncionamento();
    String retornarTipo();
}
