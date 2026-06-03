package br.com.fiap.monitoramento.modelo.propulsao;

public class PropulsaoQuimica extends SistemaPropulsao{
    private double nivelOxidante;

    public PropulsaoQuimica(double nivelOxidante) {
        super();
        this.nivelOxidante = nivelOxidante;
    }


    @Override
    public void acelerar(double porcentagem) {
        if (!motorLigado) {
            System.out.println("Erro: Não é possível acelerar. O motor químico está desligado.");
        } else if (porcentagem < 0 || porcentagem > 100) {
            System.out.println("Erro: A potência de aceleração deve estar entre 0 e 100.");
        } else {
            this.potenciaAtual = porcentagem;

            double empuxo = porcentagem * 350.5; // Fórmula simulada para o empuxo

            System.out.println("Propulsão Química ativada a " + porcentagem + "%.");
            System.out.println("Empuxo gerado: " + empuxo + " kN.");

            this.nivelOxidante -= (porcentagem * 0.2);
            if (this.nivelOxidante < 10) {
                System.out.println("ALERTA: Nível de oxidante crítico!");
            }
        }
    }

    public double getNivelOxidante() {
        return nivelOxidante;
    }
}
