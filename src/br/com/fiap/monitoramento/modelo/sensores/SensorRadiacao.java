package br.com.fiap.monitoramento.modelo.sensores;

import java.util.Random;

public class SensorRadiacao implements Sensor{

    @Override
    public double lerValor() {
        return new Random().nextDouble() * 10; // Simula nível de radiação
    }
    @Override
    public boolean verificarFuncionamento() { return true; }
    @Override
    public String retornarTipo() { return "Radiação"; }
}

