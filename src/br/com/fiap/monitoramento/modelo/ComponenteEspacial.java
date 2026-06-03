package br.com.fiap.monitoramento.modelo;

public abstract class ComponenteEspacial {

    protected int id;
    protected String nome;
    protected String status;
    protected double temperatura;

    public ComponenteEspacial(int id, String nome, String status, double temperatura) {
        this.id = id;
        this.nome = nome;
        this.status = "Desligado";
        this.temperatura = temperatura;
    }

    public void ligar () {
        this.status = "Ligar";
        System.out.println(nome + "foi ligado. ");
    }

    public void desligar() {
        this.status = "Desligado";
        System.out.println(nome + " foi desligado.");
    }

    public abstract void realizarManutenção();
}
