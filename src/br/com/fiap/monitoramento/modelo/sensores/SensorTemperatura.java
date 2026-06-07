package br.com.fiap.monitoramento.modelo.sensores;

import java.util.Random;

public class SensorTemperatura implements Sensor{
    private double limiteAtencao = 50.0;
    private double limiteAlerta = 75.0;
    private double limiteCritico = 90.0;

    @Override
    public double lerValor() {
        double valor = new Random().nextDouble() * 100; // Simula temperatura
        avaliarAlerta(valor); // Verifica automaticamente ao ler
        return valor;
    }

    private void avaliarAlerta(double valor) {
        if (valor >= limiteCritico) {
            System.out.printf("[CRÍTICO] Temperatura extrema: %.2f°C! Risco estrutural!\n", valor);
        } else if (valor >= limiteAlerta) {
            System.out.printf("[ALERTA] Temperatura alta: %.2f°C! Acionar resfriamento.\n", valor);
        } else if (valor >= limiteAtencao) {
            System.out.printf("[ATENÇÃO] Temperatura subindo: %.2f°C.\n", valor);
        } else {
            System.out.printf("[NORMAL] Temperatura estável: %.2f°C.\n", valor);
        }
    }

    @Override
    public boolean verificarFuncionamento() { return true; }

    @Override
    public String retornarTipo() { return "Temperatura"; }
}


