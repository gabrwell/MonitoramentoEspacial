package br.com.fiap.monitoramento.modelo.propulsao;

public abstract class SistemaPropulsao {
    protected double potenciaAtual;
    protected boolean motorLigado;

    public SistemaPropulsao() {
        this.potenciaAtual = 0;
        this.motorLigado = false;
    }

    public void ligarMotor() {
        this.motorLigado = true;
    }

    public void desligarMotor() {
        this.motorLigado = false;
        this.potenciaAtual = 0;
    }

    public abstract void acelerar(double porcentagem);
}

