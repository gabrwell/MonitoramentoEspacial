package br.com.fiap.monitoramento.modelo.propulsao;

public class PropulsaoEletrica extends SistemaPropulsao {
    private double nivelBateria;

    public PropulsaoEletrica(double nivelBateria) {
        super();
        this.nivelBateria = nivelBateria;

    }

    @Override
    public void acelerar(double porcentagem) {
        if (motorLigado && porcentagem >= 0 && porcentagem <= 100) {
            this.potenciaAtual = porcentagem;
            System.out.println("Propulsão Elétrica (Íons) acelerando a " + porcentagem + "%.");
            this.nivelBateria -= (porcentagem * 0.05); // Consumo simulado
        } else {
            System.out.println("Erro: Motor desligado ou potência inválida.");
        }
    }
}

