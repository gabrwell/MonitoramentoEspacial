package br.com.fiap.monitoramento.modelo.sensores;

import java.util.Random;

public class SensorTemperatura implements Sensor{
    @Override
    public double lerValor() {
        return new Random().nextDouble() * 100; // Simula temperatura entre 0 e 100
    }
    @Override
    public boolean verificarFuncionamento() { return true; }
    @Override
    public String retornarTipo() { return "Temperatura"; }
}

