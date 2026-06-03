package br.com.fiap.monitoramento.modelo.sensores;

import java.util.Random;

public class SensorPressao implements Sensor{
    @Override
    public double lerValor() {
        return new Random().nextDouble() * 50; // Simula pressão
    }
    @Override
    public boolean verificarFuncionamento() { return true; }
    @Override
    public String retornarTipo() { return "Pressão"; }
}

